package com.example.cprv.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTaskCommentDTO {
    
    @NotNull(message = "Task ID is required")
    private Long taskId;
    
    @NotBlank(message = "Comment is required")
    private String comment;
}
