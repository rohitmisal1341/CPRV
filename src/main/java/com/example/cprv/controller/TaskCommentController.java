package com.example.cprv.controller;

import com.example.cprv.dto.CreateTaskCommentDTO;
import com.example.cprv.dto.TaskCommentDTO;
import com.example.cprv.entity.User;
import com.example.cprv.repository.UserRepository;
import com.example.cprv.service.TaskCommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task-comments")
@Tag(name = "Task Comments", description = "Task comment management APIs")
public class TaskCommentController {
    
    private final TaskCommentService taskCommentService;
    private final UserRepository userRepository;
    
    public TaskCommentController(TaskCommentService taskCommentService, UserRepository userRepository) {
        this.taskCommentService = taskCommentService;
        this.userRepository = userRepository;
    }
    
    @GetMapping("/task/{taskId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT')")
    @Operation(summary = "Get comments by task", description = "Retrieve all comments for a specific task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comments retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<TaskCommentDTO>> getCommentsByTask(@Parameter(description = "Task ID") @PathVariable Long taskId) {
        List<TaskCommentDTO> comments = taskCommentService.getCommentsByTask(taskId);
        return ResponseEntity.ok(comments);
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER')")
    public ResponseEntity<List<TaskCommentDTO>> getCommentsByUser(@PathVariable Long userId) {
        List<TaskCommentDTO> comments = taskCommentService.getCommentsByUser(userId);
        return ResponseEntity.ok(comments);
    }
    
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER')")
    @Operation(summary = "Create comment", description = "Add a comment to a task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comment created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<TaskCommentDTO> createComment(@Valid @RequestBody CreateTaskCommentDTO dto, Authentication authentication) {
        String email = authentication.getName();
        Long userId = getUserIdFromEmail(email);
        TaskCommentDTO comment = taskCommentService.createComment(dto, userId);
        return ResponseEntity.ok(comment);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Delete comment", description = "Delete a comment from a task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Comment deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Comment not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Void> deleteComment(@Parameter(description = "Comment ID") @PathVariable Long id) {
        taskCommentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }
    
    private Long getUserIdFromEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getId();
    }
}
