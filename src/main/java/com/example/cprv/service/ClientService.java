package com.example.cprv.service;

import com.example.cprv.dto.ClientDTO;
import com.example.cprv.dto.CreateClientDTO;
import com.example.cprv.dto.UpdateClientDTO;
import com.example.cprv.entity.Client;
import com.example.cprv.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientService {
    
    private final ClientRepository clientRepository;
    
    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
    
    public List<ClientDTO> getAllClients() {
        return clientRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public ClientDTO getClientById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        return convertToDTO(client);
    }
    
    public List<ClientDTO> getActiveClients() {
        return clientRepository.findByStatus(true).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ClientDTO> searchClientsByCompany(String companyName) {
        return clientRepository.findByCompanyNameContainingIgnoreCase(companyName).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public ClientDTO createClient(CreateClientDTO dto) {
        if (clientRepository.existsByContactEmail(dto.getContactEmail())) {
            throw new RuntimeException("Contact email already exists");
        }
        
        Client client = new Client();
        client.setClientName(dto.getClientName());
        client.setCompanyName(dto.getCompanyName());
        client.setContactEmail(dto.getContactEmail());
        client.setPhone(dto.getPhone());
        client.setAddress(dto.getAddress());
        client.setStatus(true);
        client.setCreatedAt(java.time.LocalDateTime.now().toString());
        client.setUpdatedAt(java.time.LocalDateTime.now().toString());
        
        Client savedClient = clientRepository.save(client);
        return convertToDTO(savedClient);
    }
    
    public ClientDTO updateClient(Long id, UpdateClientDTO dto) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        
        if (dto.getClientName() != null) {
            client.setClientName(dto.getClientName());
        }
        if (dto.getCompanyName() != null) {
            client.setCompanyName(dto.getCompanyName());
        }
        if (dto.getContactEmail() != null && !dto.getContactEmail().equals(client.getContactEmail())) {
            if (clientRepository.existsByContactEmail(dto.getContactEmail())) {
                throw new RuntimeException("Contact email already exists");
            }
            client.setContactEmail(dto.getContactEmail());
        }
        if (dto.getPhone() != null) {
            client.setPhone(dto.getPhone());
        }
        if (dto.getAddress() != null) {
            client.setAddress(dto.getAddress());
        }
        if (dto.getStatus() != null) {
            client.setStatus(dto.getStatus());
        }
        
        client.setUpdatedAt(java.time.LocalDateTime.now().toString());
        Client savedClient = clientRepository.save(client);
        return convertToDTO(savedClient);
    }
    
    public void deleteClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        clientRepository.delete(client);
    }
    
    private ClientDTO convertToDTO(Client client) {
        return new ClientDTO(
                client.getId(),
                client.getClientName(),
                client.getCompanyName(),
                client.getContactEmail(),
                client.getPhone(),
                client.getAddress(),
                client.getStatus(),
                client.getCreatedAt(),
                client.getUpdatedAt()
        );
    }
}
