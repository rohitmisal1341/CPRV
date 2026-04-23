package com.example.cprv.controller;

import com.example.cprv.dto.ActivityLogDTO;
import com.example.cprv.service.ActivityLogService;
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
@RequestMapping("/api/activity-logs")
@Tag(name = "Activity Logs", description = "Activity logging APIs")
public class ActivityLogController {
    
    private final ActivityLogService activityLogService;
    
    public ActivityLogController(ActivityLogService activityLogService) {
        this.activityLogService = activityLogService;
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all activity logs", description = "Retrieve all activity logs")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Logs retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<ActivityLogDTO>> getAllLogs() {
        List<ActivityLogDTO> logs = activityLogService.getAllLogs();
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Get logs by user", description = "Retrieve activity logs for a specific user")
    public ResponseEntity<List<ActivityLogDTO>> getLogsByUser(@PathVariable String userId) {
        List<ActivityLogDTO> logs = activityLogService.getLogsByUser(userId);
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/entity/{entityType}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Get logs by entity type", description = "Retrieve activity logs for a specific entity type")
    public ResponseEntity<List<ActivityLogDTO>> getLogsByEntityType(@PathVariable String entityType) {
        List<ActivityLogDTO> logs = activityLogService.getLogsByEntityType(entityType);
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/action/{action}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Get logs by action", description = "Retrieve activity logs for a specific action")
    public ResponseEntity<List<ActivityLogDTO>> getLogsByAction(@PathVariable String action) {
        List<ActivityLogDTO> logs = activityLogService.getLogsByAction(action);
        return ResponseEntity.ok(logs);
    }
    
    @GetMapping("/date-range")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get logs by date range", description = "Retrieve activity logs within a date range")
    public ResponseEntity<List<ActivityLogDTO>> getLogsByDateRange(
            @Parameter(description = "Start date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @Parameter(description = "End date") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<ActivityLogDTO> logs = activityLogService.getLogsByDateRange(startDate, endDate);
        return ResponseEntity.ok(logs);
    }
}
