package com.example.cprv.controller;

import com.example.cprv.dto.Enable2FADTO;
import com.example.cprv.dto.Verify2FADTO;
import com.example.cprv.service.TwoFactorAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/2fa")
@Tag(name = "Two-Factor Authentication", description = "Two-factor authentication APIs")
public class TwoFactorAuthController {
    
    private final TwoFactorAuthService twoFactorAuthService;
    
    public TwoFactorAuthController(TwoFactorAuthService twoFactorAuthService) {
        this.twoFactorAuthService = twoFactorAuthService;
    }
    
    @PostMapping("/generate-secret")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Generate 2FA secret", description = "Generate a new secret key for 2FA")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Secret generated successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<String> generateSecret() {
        String secret = twoFactorAuthService.generateSecret();
        return ResponseEntity.ok(secret);
    }
    
    @PostMapping("/enable")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Enable 2FA", description = "Enable two-factor authentication for a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "2FA enabled successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid verification code"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Boolean> enable2FA(@Valid @RequestBody Enable2FADTO dto) {
        boolean enabled = twoFactorAuthService.enable2FA(dto);
        return ResponseEntity.ok(enabled);
    }
    
    @PostMapping("/verify")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Verify 2FA code", description = "Verify a 2FA code during login")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Code verified successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid code"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Boolean> verify2FA(@Valid @RequestBody Verify2FADTO dto) {
        boolean verified = twoFactorAuthService.verify2FA(dto);
        return ResponseEntity.ok(verified);
    }
    
    @PostMapping("/disable")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Disable 2FA", description = "Disable two-factor authentication for a user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "2FA disabled successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Boolean> disable2FA(@Parameter(description = "User ID") @RequestParam String userId) {
        boolean disabled = twoFactorAuthService.disable2FA(userId);
        return ResponseEntity.ok(disabled);
    }
}
