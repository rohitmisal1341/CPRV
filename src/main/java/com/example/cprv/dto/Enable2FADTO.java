package com.example.cprv.dto;

import jakarta.validation.constraints.NotBlank;

public class Enable2FADTO {
    
    @NotBlank(message = "User ID is required")
    private String userId;
    
    private String secret;
    
    private String verificationCode;
    
    public Enable2FADTO() {}
    
    public Enable2FADTO(String userId, String secret, String verificationCode) {
        this.userId = userId;
        this.secret = secret;
        this.verificationCode = verificationCode;
    }
    
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getSecret() { return secret; }
    public void setSecret(String secret) { this.secret = secret; }
    
    public String getVerificationCode() { return verificationCode; }
    public void setVerificationCode(String verificationCode) { this.verificationCode = verificationCode; }
}
