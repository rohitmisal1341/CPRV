package com.example.cprv.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "project_templates")
public class ProjectTemplate {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column
    private String description;
    
    @Column
    private String defaultStatus;
    
    @Column
    private Integer defaultDurationDays;
    
    @Column
    private Double defaultBudget;
    
    @Column
    private String taskTemplates;
    
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column
    private LocalDateTime updatedAt;
    
    public ProjectTemplate() {
        this.createdAt = LocalDateTime.now();
        this.defaultStatus = "ACTIVE";
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getDefaultStatus() { return defaultStatus; }
    public void setDefaultStatus(String defaultStatus) { this.defaultStatus = defaultStatus; }
    
    public Integer getDefaultDurationDays() { return defaultDurationDays; }
    public void setDefaultDurationDays(Integer defaultDurationDays) { this.defaultDurationDays = defaultDurationDays; }
    
    public Double getDefaultBudget() { return defaultBudget; }
    public void setDefaultBudget(Double defaultBudget) { this.defaultBudget = defaultBudget; }
    
    public String getTaskTemplates() { return taskTemplates; }
    public void setTaskTemplates(String taskTemplates) { this.taskTemplates = taskTemplates; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
