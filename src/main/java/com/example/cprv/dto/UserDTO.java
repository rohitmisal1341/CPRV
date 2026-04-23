package com.example.cprv.dto;

import com.example.cprv.enums.UserRole;
import com.example.cprv.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    
    private Long id;
    private String userId;
    private String name;
    private String email;
    private UserRole role;
    private String department;
    private UserStatus status;
    private String phoneNumber;
    private String createdAt;
    private String updatedAt;
}
