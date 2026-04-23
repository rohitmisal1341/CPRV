package com.example.cprv.service;

import com.example.cprv.dto.CreateMilestoneDTO;
import com.example.cprv.dto.MilestoneDTO;
import com.example.cprv.entity.Milestone;
import com.example.cprv.entity.Project;
import com.example.cprv.repository.MilestoneRepository;
import com.example.cprv.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MilestoneService {
    
    private final MilestoneRepository milestoneRepository;
    private final ProjectRepository projectRepository;
    
    public MilestoneService(MilestoneRepository milestoneRepository, ProjectRepository projectRepository) {
        this.milestoneRepository = milestoneRepository;
        this.projectRepository = projectRepository;
    }
    
    public MilestoneDTO createMilestone(CreateMilestoneDTO dto) {
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        Milestone milestone = new Milestone();
        milestone.setName(dto.getName());
        milestone.setDescription(dto.getDescription());
        milestone.setProject(project);
        milestone.setStatus(dto.getStatus() != null ? dto.getStatus() : "PENDING");
        
        if (dto.getDueDate() != null) {
            milestone.setDueDate(LocalDateTime.parse(dto.getDueDate()));
        }
        
        Milestone savedMilestone = milestoneRepository.save(milestone);
        return convertToDTO(savedMilestone);
    }
    
    public List<MilestoneDTO> getMilestonesByProject(Long projectId) {
        return milestoneRepository.findByProjectIdOrderByDueDateAsc(projectId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public MilestoneDTO updateMilestoneStatus(Long id, String status) {
        Milestone milestone = milestoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Milestone not found"));
        
        milestone.setStatus(status);
        if ("COMPLETED".equals(status)) {
            milestone.setCompletedDate(LocalDateTime.now());
        }
        
        milestone.setUpdatedAt(LocalDateTime.now());
        Milestone savedMilestone = milestoneRepository.save(milestone);
        return convertToDTO(savedMilestone);
    }
    
    public void deleteMilestone(Long id) {
        milestoneRepository.deleteById(id);
    }
    
    private MilestoneDTO convertToDTO(Milestone milestone) {
        return new MilestoneDTO(
                milestone.getId(),
                milestone.getName(),
                milestone.getDescription(),
                milestone.getProject() != null ? milestone.getProject().getId() : null,
                milestone.getProject() != null ? milestone.getProject().getProjectName() : null,
                milestone.getStatus(),
                milestone.getDueDate() != null ? milestone.getDueDate().toString() : null,
                milestone.getCompletedDate() != null ? milestone.getCompletedDate().toString() : null,
                milestone.getCreatedAt().toString(),
                milestone.getUpdatedAt() != null ? milestone.getUpdatedAt().toString() : null
        );
    }
}
