package com.example.cprv.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileDTO {
    
    private Long id;
    private String fileName;
    private String fileType;
    private Long fileSize;
    private String filePath;
    private String description;
    private Long projectId;
    private Long taskId;
    private Long uploadedById;
    private String uploadedByName;
    private String createdAt;
}
