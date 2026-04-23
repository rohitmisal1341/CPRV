package com.example.cprv.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateProjectTemplateDTO {
    
    @NotBlank(message = "Template name is required")
    private String name;
    
    private String description;
    
    private String defaultStatus;
    
    private Integer defaultDurationDays;
    
    private Double defaultBudget;
    
    private String taskTemplates;
    
    public CreateProjectTemplateDTO() {}
    
    public CreateProjectTemplateDTO(String name, String description, String defaultStatus, Integer defaultDurationDays, Double defaultBudget, String taskTemplates) {
        this.name = name;
        this.description = description;
        this.defaultStatus = defaultStatus;
        this.defaultDurationDays = defaultDurationDays;
        this.defaultBudget = defaultBudget;
        this.taskTemplates = taskTemplates;
    }
    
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
}
