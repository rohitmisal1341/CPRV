package com.example.cprv.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateTimeLogDTO {
    
    @NotNull(message = "Task ID is required")
    private Long taskId;
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotBlank(message = "Description is required")
    private String description;
    
    private String startTime;
    
    private String endTime;
    
    public CreateTimeLogDTO() {}
    
    public CreateTimeLogDTO(Long taskId, Long userId, String description, String startTime, String endTime) {
        this.taskId = taskId;
        this.userId = userId;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
    }
    
    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
}
