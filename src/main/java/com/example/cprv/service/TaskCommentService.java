package com.example.cprv.service;

import com.example.cprv.dto.CreateTaskCommentDTO;
import com.example.cprv.dto.TaskCommentDTO;
import com.example.cprv.entity.Task;
import com.example.cprv.entity.TaskComment;
import com.example.cprv.entity.User;
import com.example.cprv.repository.TaskCommentRepository;
import com.example.cprv.repository.TaskRepository;
import com.example.cprv.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskCommentService {
    
    private final TaskCommentRepository taskCommentRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    
    public TaskCommentService(TaskCommentRepository taskCommentRepository,
                               TaskRepository taskRepository, UserRepository userRepository) {
        this.taskCommentRepository = taskCommentRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }
    
    public List<TaskCommentDTO> getCommentsByTask(Long taskId) {
        return taskCommentRepository.findByTaskId(taskId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TaskCommentDTO> getCommentsByUser(Long userId) {
        return taskCommentRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public TaskCommentDTO createComment(CreateTaskCommentDTO dto, Long userId) {
        Task task = taskRepository.findById(dto.getTaskId())
                .orElseThrow(() -> new RuntimeException("Task not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        TaskComment comment = new TaskComment();
        comment.setTask(task);
        comment.setUser(user);
        comment.setComment(dto.getComment());
        comment.setCreatedAt(java.time.LocalDateTime.now().toString());
        
        TaskComment savedComment = taskCommentRepository.save(comment);
        return convertToDTO(savedComment);
    }
    
    public void deleteComment(Long id) {
        TaskComment comment = taskCommentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        taskCommentRepository.delete(comment);
    }
    
    private TaskCommentDTO convertToDTO(TaskComment comment) {
        return new TaskCommentDTO(
                comment.getId(),
                comment.getTask().getId(),
                comment.getUser().getId(),
                comment.getUser().getName(),
                comment.getComment(),
                comment.getCreatedAt()
        );
    }
}
