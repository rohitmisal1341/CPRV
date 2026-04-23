package com.example.cprv.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {
    
    private Long id;
    private String clientName;
    private String companyName;
    private String contactEmail;
    private String phone;
    private String address;
    private Boolean status;
    private String createdAt;
    private String updatedAt;
}
