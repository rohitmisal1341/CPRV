package com.example.cprv.dto;

public class ProjectTemplateDTO {
    private Long id;
    private String name;
    private String description;
    private String defaultStatus;
    private Integer defaultDurationDays;
    private Double defaultBudget;
    private String taskTemplates;
    private String createdAt;
    private String updatedAt;

    public ProjectTemplateDTO() {}

    public ProjectTemplateDTO(Long id, String name, String description, String defaultStatus, Integer defaultDurationDays, Double defaultBudget, String taskTemplates, String createdAt, String updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.defaultStatus = defaultStatus;
        this.defaultDurationDays = defaultDurationDays;
        this.defaultBudget = defaultBudget;
        this.taskTemplates = taskTemplates;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
