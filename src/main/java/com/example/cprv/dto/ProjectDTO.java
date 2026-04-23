package com.example.cprv.dto;

import com.example.cprv.enums.ProjectStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDTO {
    
    private Long id;
    private String projectName;
    private Long clientId;
    private String clientName;
    private LocalDate startDate;
    private LocalDate endDate;
    private ProjectStatus status;
    private String technologyStack;
    private String description;
    private Integer progress;
    private String createdAt;
    private String updatedAt;
}
