package com.example.cprv.service;

import com.example.cprv.dto.FileDTO;
import com.example.cprv.entity.File;
import com.example.cprv.mapper.FileMapper;
import com.example.cprv.repository.FileRepository;
import com.example.cprv.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class FileService {
    
    private final FileRepository fileRepository;
    private final ProjectRepository projectRepository;
    private final FileMapper fileMapper;
    
    public FileService(FileRepository fileRepository, ProjectRepository projectRepository, FileMapper fileMapper) {
        this.fileRepository = fileRepository;
        this.projectRepository = projectRepository;
        this.fileMapper = fileMapper;
    }
    
    public FileDTO uploadFile(MultipartFile multipartFile, Long projectId, String description) {
        try {
            File file = new File();
            file.setFileName(multipartFile.getOriginalFilename());
            file.setFileType(multipartFile.getContentType());
            file.setFileData(multipartFile.getBytes());
            file.setFileSize(multipartFile.getSize());
            file.setDescription(description);
            
            file.setProject(projectRepository.findById(projectId)
                    .orElseThrow(() -> new RuntimeException("Project not found")));
            
            File savedFile = fileRepository.save(file);
            return fileMapper.toDTO(savedFile);
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file", e);
        }
    }
    
    public List<FileDTO> getFilesByProject(Long projectId) {
        return fileRepository.findByProjectId(projectId).stream()
                .map(fileMapper::toDTO)
                .collect(Collectors.toList());
    }
    
    public File getFileById(Long id) {
        return fileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found"));
    }
    
    public void deleteFile(Long id) {
        fileRepository.deleteById(id);
    }
}
