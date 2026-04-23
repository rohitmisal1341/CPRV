package com.example.cprv.repository;

import com.example.cprv.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    
    Optional<Client> findByContactEmail(String contactEmail);
    
    List<Client> findByStatus(Boolean status);
    
    List<Client> findByCompanyNameContainingIgnoreCase(String companyName);
    
    boolean existsByContactEmail(String contactEmail);
}
