package com.example.cprv.dto;

import jakarta.validation.constraints.NotBlank;

public class Verify2FADTO {
    
    @NotBlank(message = "User ID is required")
    private String userId;
    
    @NotBlank(message = "Verification code is required")
    private String code;
    
    public Verify2FADTO() {}
    
    public Verify2FADTO(String userId, String code) {
        this.userId = userId;
        this.code = code;
    }
    
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
}
