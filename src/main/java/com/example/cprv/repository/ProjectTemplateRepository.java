package com.example.cprv.repository;

import com.example.cprv.entity.ProjectTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectTemplateRepository extends JpaRepository<ProjectTemplate, Long> {
    
    List<ProjectTemplate> findAllByOrderByCreatedAtDesc();
}
