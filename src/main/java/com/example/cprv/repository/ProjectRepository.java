package com.example.cprv.repository;

import com.example.cprv.entity.Project;
import com.example.cprv.enums.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    
    List<Project> findByClientId(Long clientId);
    
    List<Project> findByStatus(ProjectStatus status);
    
    List<Project> findByClient_CompanyNameContainingIgnoreCase(String companyName);
}
