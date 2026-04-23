package com.example.cprv.dto;

public class TimeLogDTO {
    private Long id;
    private Long taskId;
    private String taskName;
    private Long userId;
    private String userName;
    private String description;
    private String startTime;
    private String endTime;
    private Long durationMinutes;
    private String createdAt;

    public TimeLogDTO() {}

    public TimeLogDTO(Long id, Long taskId, String taskName, Long userId, String userName, String description, String startTime, String endTime, Long durationMinutes, String createdAt) {
        this.id = id;
        this.taskId = taskId;
        this.taskName = taskName;
        this.userId = userId;
        this.userName = userName;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }

    public String getTaskName() { return taskName; }
    public void setTaskName(String taskName) { this.taskName = taskName; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public Long getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Long durationMinutes) { this.durationMinutes = durationMinutes; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
