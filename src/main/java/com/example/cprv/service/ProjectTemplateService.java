package com.example.cprv.service;

import com.example.cprv.dto.CreateProjectTemplateDTO;
import com.example.cprv.dto.ProjectTemplateDTO;
import com.example.cprv.entity.ProjectTemplate;
import com.example.cprv.repository.ProjectTemplateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProjectTemplateService {
    
    private final ProjectTemplateRepository projectTemplateRepository;
    
    public ProjectTemplateService(ProjectTemplateRepository projectTemplateRepository) {
        this.projectTemplateRepository = projectTemplateRepository;
    }
    
    public ProjectTemplateDTO createTemplate(CreateProjectTemplateDTO dto) {
        ProjectTemplate template = new ProjectTemplate();
        template.setName(dto.getName());
        template.setDescription(dto.getDescription());
        template.setDefaultStatus(dto.getDefaultStatus() != null ? dto.getDefaultStatus() : "ACTIVE");
        template.setDefaultDurationDays(dto.getDefaultDurationDays());
        template.setDefaultBudget(dto.getDefaultBudget());
        template.setTaskTemplates(dto.getTaskTemplates());
        
        ProjectTemplate savedTemplate = projectTemplateRepository.save(template);
        return convertToDTO(savedTemplate);
    }
    
    public List<ProjectTemplateDTO> getAllTemplates() {
        return projectTemplateRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public ProjectTemplateDTO getTemplateById(Long id) {
        ProjectTemplate template = projectTemplateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found"));
        return convertToDTO(template);
    }
    
    public ProjectTemplateDTO updateTemplate(Long id, CreateProjectTemplateDTO dto) {
        ProjectTemplate template = projectTemplateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found"));
        
        template.setName(dto.getName());
        template.setDescription(dto.getDescription());
        if (dto.getDefaultStatus() != null) {
            template.setDefaultStatus(dto.getDefaultStatus());
        }
        template.setDefaultDurationDays(dto.getDefaultDurationDays());
        template.setDefaultBudget(dto.getDefaultBudget());
        template.setTaskTemplates(dto.getTaskTemplates());
        template.setUpdatedAt(java.time.LocalDateTime.now());
        
        ProjectTemplate savedTemplate = projectTemplateRepository.save(template);
        return convertToDTO(savedTemplate);
    }
    
    public void deleteTemplate(Long id) {
        projectTemplateRepository.deleteById(id);
    }
    
    private ProjectTemplateDTO convertToDTO(ProjectTemplate template) {
        return new ProjectTemplateDTO(
                template.getId(),
                template.getName(),
                template.getDescription(),
                template.getDefaultStatus(),
                template.getDefaultDurationDays(),
                template.getDefaultBudget(),
                template.getTaskTemplates(),
                template.getCreatedAt().toString(),
                template.getUpdatedAt() != null ? template.getUpdatedAt().toString() : null
        );
    }
}
