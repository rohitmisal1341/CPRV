package com.example.cprv.dto;

import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateClientDTO {
    
    private String clientName;
    
    private String companyName;
    
    @Email(message = "Invalid email format")
    private String contactEmail;
    
    private String phone;
    
    private String address;
    
    private Boolean status;
}
