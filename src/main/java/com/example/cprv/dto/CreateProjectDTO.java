package com.example.cprv.dto;

import com.example.cprv.enums.ProjectStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateProjectDTO {
    
    private String projectName;
    
    @NotNull(message = "Client ID is required")
    private Long clientId;
    
    @NotNull(message = "Start date is required")
    private LocalDate startDate;
    
    private LocalDate endDate;
    
    private ProjectStatus status;
    
    private String technologyStack;
    
    private String description;
}
