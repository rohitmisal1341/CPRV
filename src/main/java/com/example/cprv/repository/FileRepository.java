package com.example.cprv.repository;

import com.example.cprv.entity.File;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileRepository extends JpaRepository<File, Long> {
    
    List<File> findByProjectId(Long projectId);
    
    List<File> findByTaskId(Long taskId);
    
    List<File> findByUploadedById(Long uploadedById);
}
