package com.example.cprv.dto;

import com.example.cprv.enums.UserRole;
import com.example.cprv.enums.UserStatus;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserDTO {
    
    private String name;
    
    @Email(message = "Invalid email format")
    private String email;
    
    private String password;
    
    private UserRole role;
    
    private String department;
    
    private UserStatus status;
    
    private String phoneNumber;
}
