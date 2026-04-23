package com.example.cprv.controller;

import com.example.cprv.dto.PasswordResetConfirmDTO;
import com.example.cprv.dto.PasswordResetRequestDTO;
import com.example.cprv.service.PasswordResetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/password-reset")
@Tag(name = "Password Reset", description = "Password reset APIs")
public class PasswordResetController {
    
    private final PasswordResetService passwordResetService;
    
    public PasswordResetController(PasswordResetService passwordResetService) {
        this.passwordResetService = passwordResetService;
    }
    
    @PostMapping("/request")
    @Operation(summary = "Request password reset", description = "Send a password reset email")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Password reset email sent"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<String> requestPasswordReset(@Valid @RequestBody PasswordResetRequestDTO dto) {
        passwordResetService.requestPasswordReset(dto.getEmail());
        return ResponseEntity.ok("Password reset link sent to your email");
    }
    
    @PostMapping("/confirm")
    @Operation(summary = "Confirm password reset", description = "Reset password with token")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Password reset successful"),
            @ApiResponse(responseCode = "400", description = "Invalid or expired token")
    })
    public ResponseEntity<String> confirmPasswordReset(@Valid @RequestBody PasswordResetConfirmDTO dto) {
        passwordResetService.confirmPasswordReset(dto.getToken(), dto.getNewPassword());
        return ResponseEntity.ok("Password reset successfully");
    }
}
