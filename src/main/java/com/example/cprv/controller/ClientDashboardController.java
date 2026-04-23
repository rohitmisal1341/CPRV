package com.example.cprv.controller;

import com.example.cprv.service.ClientDashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@Tag(name = "Client Dashboard", description = "Client dashboard and reporting APIs")
public class ClientDashboardController {
    
    private final ClientDashboardService clientDashboardService;
    
    public ClientDashboardController(ClientDashboardService clientDashboardService) {
        this.clientDashboardService = clientDashboardService;
    }
    
    @GetMapping("/client/{clientId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'CLIENT')")
    @Operation(summary = "Get client dashboard", description = "Retrieve dashboard data for a specific client including projects and statistics")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Dashboard data retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Client not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Map<String, Object>> getClientDashboard(@Parameter(description = "Client ID") @PathVariable Long clientId) {
        Map<String, Object> dashboard = clientDashboardService.getClientDashboard(clientId);
        return ResponseEntity.ok(dashboard);
    }
    
    @GetMapping("/project/{projectId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'CLIENT')")
    @Operation(summary = "Get project details", description = "Retrieve detailed information about a project including tasks and resources")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Project details retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Project not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Map<String, Object>> getProjectDetails(@Parameter(description = "Project ID") @PathVariable Long projectId) {
        Map<String, Object> details = clientDashboardService.getProjectDetails(projectId);
        return ResponseEntity.ok(details);
    }
    
    @GetMapping("/project/{projectId}/progress")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'CLIENT')")
    @Operation(summary = "Get project progress", description = "Retrieve progress statistics for a project")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Progress data retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Project not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Map<String, Object>> getProjectProgress(@Parameter(description = "Project ID") @PathVariable Long projectId) {
        Map<String, Object> progress = clientDashboardService.getProjectProgress(projectId);
        return ResponseEntity.ok(progress);
    }
    
    @GetMapping("/client/{clientId}/report")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'CLIENT')")
    @Operation(summary = "Get client report", description = "Generate a comprehensive report for a client including all projects and statistics")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Report generated successfully"),
            @ApiResponse(responseCode = "404", description = "Client not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Map<String, Object>> getClientReport(@Parameter(description = "Client ID") @PathVariable Long clientId) {
        Map<String, Object> report = clientDashboardService.getClientReport(clientId);
        return ResponseEntity.ok(report);
    }
}
