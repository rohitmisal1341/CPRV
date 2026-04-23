package com.example.cprv.dto;

import com.example.cprv.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    
    private String token;
    private String userId;
    private String name;
    private String email;
    private UserRole role;
}
