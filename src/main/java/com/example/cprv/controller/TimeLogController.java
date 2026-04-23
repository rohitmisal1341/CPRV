package com.example.cprv.controller;

import com.example.cprv.dto.CreateTimeLogDTO;
import com.example.cprv.dto.TimeLogDTO;
import com.example.cprv.service.TimeLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/time-logs")
@Tag(name = "Time Logs", description = "Time tracking APIs")
public class TimeLogController {
    
    private final TimeLogService timeLogService;
    
    public TimeLogController(TimeLogService timeLogService) {
        this.timeLogService = timeLogService;
    }
    
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER')")
    @Operation(summary = "Create time log", description = "Start tracking time for a task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Time log created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<TimeLogDTO> createTimeLog(@Valid @RequestBody CreateTimeLogDTO dto) {
        TimeLogDTO timeLog = timeLogService.createTimeLog(dto);
        return ResponseEntity.ok(timeLog);
    }
    
    @PostMapping("/{id}/stop")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER')")
    @Operation(summary = "Stop time log", description = "Stop tracking time for a task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Time log stopped successfully"),
            @ApiResponse(responseCode = "404", description = "Time log not found"),
            @ApiResponse(responseCode = "400", description = "Time log already stopped"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<TimeLogDTO> stopTimeLog(@Parameter(description = "Time log ID") @PathVariable Long id) {
        TimeLogDTO timeLog = timeLogService.stopTimeLog(id);
        return ResponseEntity.ok(timeLog);
    }
    
    @GetMapping("/task/{taskId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT')")
    @Operation(summary = "Get time logs by task", description = "Retrieve all time logs for a specific task")
    public ResponseEntity<List<TimeLogDTO>> getTimeLogsByTask(@PathVariable Long taskId) {
        List<TimeLogDTO> timeLogs = timeLogService.getTimeLogsByTask(taskId);
        return ResponseEntity.ok(timeLogs);
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER')")
    @Operation(summary = "Get time logs by user", description = "Retrieve all time logs for a specific user")
    public ResponseEntity<List<TimeLogDTO>> getTimeLogsByUser(@PathVariable Long userId) {
        List<TimeLogDTO> timeLogs = timeLogService.getTimeLogsByUser(userId);
        return ResponseEntity.ok(timeLogs);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete time log", description = "Delete a time log")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Time log deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Time log not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Void> deleteTimeLog(@Parameter(description = "Time log ID") @PathVariable Long id) {
        timeLogService.deleteTimeLog(id);
        return ResponseEntity.noContent().build();
    }
}
