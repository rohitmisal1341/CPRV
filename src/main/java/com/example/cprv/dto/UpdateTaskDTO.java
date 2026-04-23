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
public class UpdateTaskDTO {
    
    private String taskName;
    
    private Long assignedDeveloperId;
    
    private TaskStatus status;
    
    private TaskPriority priority;
    
    private LocalDate deadline;
    
    private String description;
}
