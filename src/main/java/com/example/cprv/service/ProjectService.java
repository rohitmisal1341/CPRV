package com.example.cprv.service;

import com.example.cprv.dto.CreateProjectDTO;
import com.example.cprv.dto.ProjectDTO;
import com.example.cprv.dto.UpdateProjectDTO;
import com.example.cprv.entity.Client;
import com.example.cprv.entity.Project;
import com.example.cprv.enums.ProjectStatus;
import com.example.cprv.repository.ClientRepository;
import com.example.cprv.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {
    
    private final ProjectRepository projectRepository;
    private final ClientRepository clientRepository;
    
    public ProjectService(ProjectRepository projectRepository, ClientRepository clientRepository) {
        this.projectRepository = projectRepository;
        this.clientRepository = clientRepository;
    }
    
    public List<ProjectDTO> getAllProjects() {
        return projectRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public ProjectDTO getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        return convertToDTO(project);
    }
    
    public List<ProjectDTO> getProjectsByClient(Long clientId) {
        return projectRepository.findByClientId(clientId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDTO> getProjectsByStatus(ProjectStatus status) {
        return projectRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public ProjectDTO createProject(CreateProjectDTO dto) {
        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));
        
        Project project = new Project();
        project.setProjectName(dto.getProjectName());
        project.setClient(client);
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setStatus(dto.getStatus() != null ? dto.getStatus() : ProjectStatus.PLANNING);
        project.setTechnologyStack(dto.getTechnologyStack());
        project.setDescription(dto.getDescription());
        project.setProgress(0);
        project.setCreatedAt(java.time.LocalDateTime.now().toString());
        project.setUpdatedAt(java.time.LocalDateTime.now().toString());
        
        Project savedProject = projectRepository.save(project);
        return convertToDTO(savedProject);
    }
    
    public ProjectDTO updateProject(Long id, UpdateProjectDTO dto) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        if (dto.getProjectName() != null) {
            project.setProjectName(dto.getProjectName());
        }
        if (dto.getStartDate() != null) {
            project.setStartDate(dto.getStartDate());
        }
        if (dto.getEndDate() != null) {
            project.setEndDate(dto.getEndDate());
        }
        if (dto.getStatus() != null) {
            project.setStatus(dto.getStatus());
        }
        if (dto.getTechnologyStack() != null) {
            project.setTechnologyStack(dto.getTechnologyStack());
        }
        if (dto.getDescription() != null) {
            project.setDescription(dto.getDescription());
        }
        
        project.setUpdatedAt(java.time.LocalDateTime.now().toString());
        Project savedProject = projectRepository.save(project);
        return convertToDTO(savedProject);
    }
    
    public ProjectDTO updateProjectProgress(Long id, Integer progress) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        project.setProgress(progress);
        project.setUpdatedAt(java.time.LocalDateTime.now().toString());
        Project savedProject = projectRepository.save(project);
        return convertToDTO(savedProject);
    }
    
    public void deleteProject(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        projectRepository.delete(project);
    }
    
    private ProjectDTO convertToDTO(Project project) {
        return new ProjectDTO(
                project.getId(),
                project.getProjectName(),
                project.getClient().getId(),
                project.getClient().getCompanyName(),
                project.getStartDate(),
                project.getEndDate(),
                project.getStatus(),
                project.getTechnologyStack(),
                project.getDescription(),
                project.getProgress(),
                project.getCreatedAt(),
                project.getUpdatedAt()
        );
    }
}
