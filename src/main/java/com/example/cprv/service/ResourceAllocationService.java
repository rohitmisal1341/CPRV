package com.example.cprv.service;

import com.example.cprv.dto.CreateResourceAllocationDTO;
import com.example.cprv.dto.ResourceAllocationDTO;
import com.example.cprv.entity.Project;
import com.example.cprv.entity.ResourceAllocation;
import com.example.cprv.entity.User;
import com.example.cprv.repository.ProjectRepository;
import com.example.cprv.repository.ResourceAllocationRepository;
import com.example.cprv.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResourceAllocationService {
    
    private final ResourceAllocationRepository resourceAllocationRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    
    public ResourceAllocationService(ResourceAllocationRepository resourceAllocationRepository,
                                       UserRepository userRepository, ProjectRepository projectRepository) {
        this.resourceAllocationRepository = resourceAllocationRepository;
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
    }
    
    public List<ResourceAllocationDTO> getAllAllocations() {
        return resourceAllocationRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public ResourceAllocationDTO getAllocationById(Long id) {
        ResourceAllocation allocation = resourceAllocationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resource allocation not found"));
        return convertToDTO(allocation);
    }
    
    public List<ResourceAllocationDTO> getAllocationsByUser(Long userId) {
        return resourceAllocationRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ResourceAllocationDTO> getAllocationsByProject(Long projectId) {
        return resourceAllocationRepository.findByProjectId(projectId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ResourceAllocationDTO> getActiveAllocations() {
        return resourceAllocationRepository.findByStatus(true).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public ResourceAllocationDTO createAllocation(CreateResourceAllocationDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        ResourceAllocation allocation = new ResourceAllocation();
        allocation.setUser(user);
        allocation.setProject(project);
        allocation.setRoleInProject(dto.getRoleInProject());
        allocation.setAllocationPercentage(dto.getAllocationPercentage());
        allocation.setStatus(true);
        allocation.setCreatedAt(java.time.LocalDateTime.now().toString());
        allocation.setUpdatedAt(java.time.LocalDateTime.now().toString());
        
        ResourceAllocation savedAllocation = resourceAllocationRepository.save(allocation);
        return convertToDTO(savedAllocation);
    }
    
    public ResourceAllocationDTO updateAllocation(Long id, CreateResourceAllocationDTO dto) {
        ResourceAllocation allocation = resourceAllocationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resource allocation not found"));
        
        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            allocation.setUser(user);
        }
        if (dto.getProjectId() != null) {
            Project project = projectRepository.findById(dto.getProjectId())
                    .orElseThrow(() -> new RuntimeException("Project not found"));
            allocation.setProject(project);
        }
        if (dto.getRoleInProject() != null) {
            allocation.setRoleInProject(dto.getRoleInProject());
        }
        if (dto.getAllocationPercentage() != null) {
            allocation.setAllocationPercentage(dto.getAllocationPercentage());
        }
        
        allocation.setUpdatedAt(java.time.LocalDateTime.now().toString());
        ResourceAllocation savedAllocation = resourceAllocationRepository.save(allocation);
        return convertToDTO(savedAllocation);
    }
    
    public ResourceAllocationDTO updateAllocationStatus(Long id, Boolean status) {
        ResourceAllocation allocation = resourceAllocationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resource allocation not found"));
        
        allocation.setStatus(status);
        allocation.setUpdatedAt(java.time.LocalDateTime.now().toString());
        ResourceAllocation savedAllocation = resourceAllocationRepository.save(allocation);
        return convertToDTO(savedAllocation);
    }
    
    public void deleteAllocation(Long id) {
        ResourceAllocation allocation = resourceAllocationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resource allocation not found"));
        resourceAllocationRepository.delete(allocation);
    }
    
    private ResourceAllocationDTO convertToDTO(ResourceAllocation allocation) {
        return new ResourceAllocationDTO(
                allocation.getId(),
                allocation.getUser().getId(),
                allocation.getUser().getName(),
                allocation.getProject().getId(),
                allocation.getProject().getProjectName(),
                allocation.getRoleInProject(),
                allocation.getAllocationPercentage(),
                allocation.getStatus(),
                allocation.getCreatedAt(),
                allocation.getUpdatedAt()
        );
    }
}
