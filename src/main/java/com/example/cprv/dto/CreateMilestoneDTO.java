package com.example.cprv.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateMilestoneDTO {
    
    @NotBlank(message = "Milestone name is required")
    private String name;
    
    private String description;
    
    @NotNull(message = "Project ID is required")
    private Long projectId;
    
    private String status;
    
    private String dueDate;
    
    public CreateMilestoneDTO() {}
    
    public CreateMilestoneDTO(String name, String description, Long projectId, String status, String dueDate) {
        this.name = name;
        this.description = description;
        this.projectId = projectId;
        this.status = status;
        this.dueDate = dueDate;
    }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
}
