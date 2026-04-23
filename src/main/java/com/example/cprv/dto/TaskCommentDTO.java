package com.example.cprv.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskCommentDTO {
    
    private Long id;
    private Long taskId;
    private Long userId;
    private String userName;
    private String comment;
    private String createdAt;
}
