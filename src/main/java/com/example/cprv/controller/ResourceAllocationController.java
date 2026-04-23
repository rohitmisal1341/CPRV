package com.example.cprv.controller;

import com.example.cprv.dto.CreateResourceAllocationDTO;
import com.example.cprv.dto.ResourceAllocationDTO;
import com.example.cprv.service.ResourceAllocationService;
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
import java.util.Map;

@RestController
@RequestMapping("/api/resource-allocations")
@Tag(name = "Resource Allocation", description = "Resource allocation management APIs")
public class ResourceAllocationController {
    
    private final ResourceAllocationService resourceAllocationService;
    
    public ResourceAllocationController(ResourceAllocationService resourceAllocationService) {
        this.resourceAllocationService = resourceAllocationService;
    }
    
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Get all allocations", description = "Retrieve all resource allocations")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Allocations retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<ResourceAllocationDTO>> getAllAllocations() {
        List<ResourceAllocationDTO> allocations = resourceAllocationService.getAllAllocations();
        return ResponseEntity.ok(allocations);
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<ResourceAllocationDTO> getAllocationById(@PathVariable Long id) {
        ResourceAllocationDTO allocation = resourceAllocationService.getAllocationById(id);
        return ResponseEntity.ok(allocation);
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER')")
    public ResponseEntity<List<ResourceAllocationDTO>> getAllocationsByUser(@PathVariable Long userId) {
        List<ResourceAllocationDTO> allocations = resourceAllocationService.getAllocationsByUser(userId);
        return ResponseEntity.ok(allocations);
    }
    
    @GetMapping("/project/{projectId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'CLIENT')")
    public ResponseEntity<List<ResourceAllocationDTO>> getAllocationsByProject(@PathVariable Long projectId) {
        List<ResourceAllocationDTO> allocations = resourceAllocationService.getAllocationsByProject(projectId);
        return ResponseEntity.ok(allocations);
    }
    
    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<List<ResourceAllocationDTO>> getActiveAllocations() {
        List<ResourceAllocationDTO> allocations = resourceAllocationService.getActiveAllocations();
        return ResponseEntity.ok(allocations);
    }
    
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Create allocation", description = "Allocate a developer to a project")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Allocation created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<ResourceAllocationDTO> createAllocation(@Valid @RequestBody CreateResourceAllocationDTO dto) {
        ResourceAllocationDTO allocation = resourceAllocationService.createAllocation(dto);
        return ResponseEntity.ok(allocation);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Update allocation", description = "Update an existing resource allocation")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Allocation updated successfully"),
            @ApiResponse(responseCode = "404", description = "Allocation not found"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<ResourceAllocationDTO> updateAllocation(@Parameter(description = "Allocation ID") @PathVariable Long id, @Valid @RequestBody CreateResourceAllocationDTO dto) {
        ResourceAllocationDTO allocation = resourceAllocationService.updateAllocation(id, dto);
        return ResponseEntity.ok(allocation);
    }
    
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<ResourceAllocationDTO> updateAllocationStatus(@PathVariable Long id, @RequestBody Map<String, Boolean> status) {
        ResourceAllocationDTO allocation = resourceAllocationService.updateAllocationStatus(id, status.get("status"));
        return ResponseEntity.ok(allocation);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete allocation", description = "Delete a resource allocation")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Allocation deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Allocation not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Void> deleteAllocation(@Parameter(description = "Allocation ID") @PathVariable Long id) {
        resourceAllocationService.deleteAllocation(id);
        return ResponseEntity.noContent().build();
    }
}
