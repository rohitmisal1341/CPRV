package com.example.cprv.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResourceAllocationDTO {
    
    private Long id;
    private Long userId;
    private String userName;
    private Long projectId;
    private String projectName;
    private String roleInProject;
    private Integer allocationPercentage;
    private Boolean status;
    private String createdAt;
    private String updatedAt;
}
