package com.example.cprv.dto;

import com.example.cprv.enums.TaskPriority;
import com.example.cprv.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTaskDTO {
    
    @NotBlank(message = "Task name is required")
    private String taskName;
    
    @NotNull(message = "Project ID is required")
    private Long projectId;
    
    private Long assignedDeveloperId;
    
    private TaskStatus status;
    
    private TaskPriority priority;
    
    private LocalDate deadline;
    
    private String description;
}
