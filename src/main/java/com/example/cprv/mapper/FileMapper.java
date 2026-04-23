package com.example.cprv.mapper;

import com.example.cprv.dto.FileDTO;
import com.example.cprv.entity.File;
import org.springframework.stereotype.Component;

@Component
public class FileMapper {
    
    public FileDTO toDTO(File file) {
        FileDTO dto = new FileDTO();
        dto.setId(file.getId());
        dto.setFileName(file.getFileName());
        dto.setFileType(file.getFileType());
        dto.setFileSize(file.getFileSize());
        dto.setDescription(file.getDescription());
        dto.setProjectId(file.getProject() != null ? file.getProject().getId() : null);
        dto.setTaskId(file.getTask() != null ? file.getTask().getId() : null);
        dto.setUploadedById(file.getUploadedBy() != null ? file.getUploadedBy().getId() : null);
        dto.setUploadedByName(file.getUploadedBy() != null ? file.getUploadedBy().getName() : null);
        dto.setCreatedAt(file.getCreatedAt());
        return dto;
    }
    
    public File toEntity(FileDTO dto) {
        File file = new File();
        file.setId(dto.getId());
        file.setFileName(dto.getFileName());
        file.setFileType(dto.getFileType());
        file.setFileSize(dto.getFileSize());
        file.setDescription(dto.getDescription());
        return file;
    }
}
