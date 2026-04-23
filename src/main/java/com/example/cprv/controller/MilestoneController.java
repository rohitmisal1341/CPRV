package com.example.cprv.controller;

import com.example.cprv.dto.CreateMilestoneDTO;
import com.example.cprv.dto.MilestoneDTO;
import com.example.cprv.service.MilestoneService;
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
@RequestMapping("/api/milestones")
@Tag(name = "Milestones", description = "Project milestone management APIs")
public class MilestoneController {
    
    private final MilestoneService milestoneService;
    
    public MilestoneController(MilestoneService milestoneService) {
        this.milestoneService = milestoneService;
    }
    
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Create milestone", description = "Create a new milestone for a project")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Milestone created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<MilestoneDTO> createMilestone(@Valid @RequestBody CreateMilestoneDTO dto) {
        MilestoneDTO milestone = milestoneService.createMilestone(dto);
        return ResponseEntity.ok(milestone);
    }
    
    @GetMapping("/project/{projectId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT')")
    @Operation(summary = "Get milestones by project", description = "Retrieve all milestones for a specific project")
    public ResponseEntity<List<MilestoneDTO>> getMilestonesByProject(@PathVariable Long projectId) {
        List<MilestoneDTO> milestones = milestoneService.getMilestonesByProject(projectId);
        return ResponseEntity.ok(milestones);
    }
    
    @PutMapping("/{id}/status")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Update milestone status", description = "Update the status of a milestone")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Milestone status updated successfully"),
            @ApiResponse(responseCode = "404", description = "Milestone not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<MilestoneDTO> updateMilestoneStatus(
            @Parameter(description = "Milestone ID") @PathVariable Long id,
            @Parameter(description = "New status") @RequestParam String status) {
        MilestoneDTO milestone = milestoneService.updateMilestoneStatus(id, status);
        return ResponseEntity.ok(milestone);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Delete milestone", description = "Delete a milestone")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Milestone deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Milestone not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Void> deleteMilestone(@Parameter(description = "Milestone ID") @PathVariable Long id) {
        milestoneService.deleteMilestone(id);
        return ResponseEntity.noContent().build();
    }
}
