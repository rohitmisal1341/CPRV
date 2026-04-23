package com.example.cprv.dto;

import com.example.cprv.enums.TaskPriority;
import com.example.cprv.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {
    
    private Long id;
    private String taskName;
    private Long projectId;
    private String projectName;
    private Long assignedDeveloperId;
    private String assignedDeveloperName;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDate deadline;
    private String description;
    private String createdAt;
    private String updatedAt;
}
