package com.example.cprv.controller;

import com.example.cprv.dto.AuditTrailDTO;
import com.example.cprv.service.AuditTrailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/audit-trails")
@Tag(name = "Audit Trails", description = "Audit trail management APIs")
public class AuditTrailController {
    
    private final AuditTrailService auditTrailService;
    
    public AuditTrailController(AuditTrailService auditTrailService) {
        this.auditTrailService = auditTrailService;
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all audit logs", description = "Retrieve all audit logs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Audit logs retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<AuditTrailDTO>> getAllAuditLogs() {
        List<AuditTrailDTO> auditLogs = auditTrailService.getAllAuditLogs();
        return ResponseEntity.ok(auditLogs);
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get audit logs by user", description = "Retrieve audit logs for a specific user")
    public ResponseEntity<List<AuditTrailDTO>> getAuditLogsByUser(@PathVariable String userId) {
        List<AuditTrailDTO> auditLogs = auditTrailService.getAuditLogsByUser(userId);
        return ResponseEntity.ok(auditLogs);
    }
    
    @GetMapping("/entity/{entityType}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get audit logs by entity type", description = "Retrieve audit logs for a specific entity type")
    public ResponseEntity<List<AuditTrailDTO>> getAuditLogsByEntityType(@PathVariable String entityType) {
        List<AuditTrailDTO> auditLogs = auditTrailService.getAuditLogsByEntityType(entityType);
        return ResponseEntity.ok(auditLogs);
    }
    
    @GetMapping("/action/{action}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get audit logs by action", description = "Retrieve audit logs for a specific action")
    public ResponseEntity<List<AuditTrailDTO>> getAuditLogsByAction(@PathVariable String action) {
        List<AuditTrailDTO> auditLogs = auditTrailService.getAuditLogsByAction(action);
        return ResponseEntity.ok(auditLogs);
    }
    
    @GetMapping("/date-range")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get audit logs by date range", description = "Retrieve audit logs within a date range")
    public ResponseEntity<List<AuditTrailDTO>> getAuditLogsByDateRange(
            @Parameter(description = "Start date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @Parameter(description = "End date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<AuditTrailDTO> auditLogs = auditTrailService.getAuditLogsByDateRange(startDate, endDate);
        return ResponseEntity.ok(auditLogs);
    }
}
