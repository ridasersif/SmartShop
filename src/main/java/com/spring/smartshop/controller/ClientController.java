package com.spring.smartshop.controller;

import com.spring.smartshop.dto.request.ClientRequestDTO;
import com.spring.smartshop.dto.response.ClientResponseDTO;
import com.spring.smartshop.response.SuccessResponse;
import com.spring.smartshop.service.interfaces.IClientService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @PostMapping
    public ResponseEntity<SuccessResponse<ClientResponseDTO>> createClient(
            @Valid @RequestBody ClientRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        ClientResponseDTO client = clientService.createClient(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(SuccessResponse.of(HttpStatus.CREATED, "Client créé avec succès", client, httpRequest.getRequestURI()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<ClientResponseDTO>> updateClient(
            @PathVariable Long id,
            @Valid @RequestBody ClientRequestDTO request,
            HttpServletRequest httpRequest
    ) {
        ClientResponseDTO client = clientService.updateClient(id, request);
        return ResponseEntity.ok(SuccessResponse.of(HttpStatus.OK, "Client mis à jour avec succès", client, httpRequest.getRequestURI()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SuccessResponse<ClientResponseDTO>> getClientById(
            @PathVariable Long id,
            HttpServletRequest httpRequest
    ) {
        ClientResponseDTO client = clientService.getClientById(id);
        return ResponseEntity.ok(SuccessResponse.of(HttpStatus.OK, "Client récupéré avec succès", client, httpRequest.getRequestURI()));
    }

    @GetMapping
    public ResponseEntity<SuccessResponse<List<ClientResponseDTO>>> getAllClients(HttpServletRequest httpRequest) {
        List<ClientResponseDTO> clients = clientService.getAllClients();
        return ResponseEntity.ok(SuccessResponse.of(HttpStatus.OK, "Liste des clients", clients, httpRequest.getRequestURI()));
    }

    @DeleteMapping("/soft/{id}")
    public ResponseEntity<SuccessResponse<Void>> softDelete(
            @PathVariable Long id,
            HttpServletRequest httpRequest
    ) {
        clientService.softDeleteClient(id);
        return ResponseEntity.ok(SuccessResponse.of(HttpStatus.OK, "Client supprimé avec succès", null, httpRequest.getRequestURI()));
    }

    @DeleteMapping("/hard/{id}")
    public ResponseEntity<SuccessResponse<Void>> hardDelete(
            @PathVariable Long id,
            HttpServletRequest httpRequest
    ) {
        clientService.hardDeleteClient(id);
        return ResponseEntity.ok(SuccessResponse.of(HttpStatus.OK, "Client supprimé avec succès", null, httpRequest.getRequestURI()));
    }
}
