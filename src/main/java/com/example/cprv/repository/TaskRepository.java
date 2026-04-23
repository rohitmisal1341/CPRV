package com.example.cprv.repository;

import com.example.cprv.entity.Task;
import com.example.cprv.enums.TaskStatus;
import com.example.cprv.enums.TaskPriority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    List<Task> findByProjectId(Long projectId);
    
    List<Task> findByAssignedDeveloperId(Long developerId);
    
    List<Task> findByStatus(TaskStatus status);
    
    List<Task> findByPriority(TaskPriority priority);
    
    List<Task> findByProjectIdAndStatus(Long projectId, TaskStatus status);
}
