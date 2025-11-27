package com.spring.smartshop.service.impl;

import com.spring.smartshop.dto.request.ClientRequestDTO;
import com.spring.smartshop.dto.response.ClientResponseDTO;
import com.spring.smartshop.entity.Client;
import com.spring.smartshop.entity.User;
import com.spring.smartshop.enums.CustomerTier;
import com.spring.smartshop.exception.BusinessRuleException;
import com.spring.smartshop.exception.CustomException;
import com.spring.smartshop.exception.ResourceNotFoundException;
import com.spring.smartshop.mapper.ClientMapper;
import com.spring.smartshop.repository.ClientRepository;
import com.spring.smartshop.repository.UserRepository;
import com.spring.smartshop.service.interfaces.IClientService;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ClientServiceImpl implements IClientService {

    private final UserRepository userRepository;
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    @Transactional
    public ClientResponseDTO createClient(ClientRequestDTO request) {

        // Validation: email unique
        if (clientRepository.existsByEmail(request.getEmail())) {
            throw new BusinessRuleException("L'email est déjà utilisé");
        }

        // Validation: username unique
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BusinessRuleException("Le nom d'utilisateur est déjà utilisé");
        }

        // Créer User
        User user = clientMapper.toUser(request);
        userRepository.save(user);

        // Créer Client
        Client client = clientMapper.toClient(request, user);
        client.setTier(CustomerTier.BASIC); // Tier par défaut
        clientRepository.save(client);

        return clientMapper.toResponse(client);
    }

    @Override
    public ClientResponseDTO updateClient(Long id, ClientRequestDTO request) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec ID: " + id));

        // Vérifier si email change et unique
        if (!client.getEmail().equals(request.getEmail()) && clientRepository.existsByEmail(request.getEmail())) {
            throw new BusinessRuleException("L'email est déjà utilisé");
        }

        // Vérifier username change et unique
        User user = client.getUser();
        if (!user.getUsername().equals(request.getUsername()) && userRepository.existsByUsername(request.getUsername())) {
            throw new BusinessRuleException("Le nom d'utilisateur est déjà utilisé");
        }

        // Mettre à jour User
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        userRepository.save(user);

        // Mettre à jour Client
        client.setName(request.getName());
        client.setEmail(request.getEmail());
        clientRepository.save(client);

        return clientMapper.toResponse(client);
    }

    @Override
    public ClientResponseDTO getClientById(Long id) {
        Client client = clientRepository.findById(id)
                .filter(Client::getActive)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec ID: " + id));
        return clientMapper.toResponse(client);
    }

    @Override
    public List<ClientResponseDTO> getAllClients() {
        return clientRepository.findByActiveTrue()
                .stream()
                .map(clientMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void softDeleteClient(Long id){
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec ID: " + id));

        if (client.isDeleted()) {
            throw new BusinessRuleException("Ce client a déjà été supprimé.");
        }

        client.softDelete();
        client.getUser().softDelete();
        clientRepository.save(client);


        if (client.getDeletedAt() == null || client.getActive()) {
            throw new CustomException(
                    "Une erreur est survenue lors de la suppression du client."
            );
        }
    }

    @Override
    public void hardDeleteClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé avec ID: " + id));
        userRepository.delete(client.getUser());
        clientRepository.delete(client);

        if (clientRepository.existsById(id)) {
            throw new CustomException(
                    "Impossible de supprimer définitivement ce client. Veuillez réessayer."
            );
        }

    }
}
