package com.spring.smartshop.service.interfaces;

import com.spring.smartshop.dto.request.ClientRequestDTO;
import com.spring.smartshop.dto.response.ClientResponseDTO;

import java.util.List;

public interface IClientService {

    ClientResponseDTO createClient(ClientRequestDTO request);

    ClientResponseDTO updateClient(Long id, ClientRequestDTO request);

    ClientResponseDTO getClientById(Long id);

    List<ClientResponseDTO> getAllClients();

    void softDeleteClient(Long id);
    void hardDeleteClient(Long id);

}
