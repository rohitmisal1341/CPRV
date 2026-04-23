package com.example.cprv.controller;

import com.example.cprv.dto.CreateProjectTemplateDTO;
import com.example.cprv.dto.ProjectTemplateDTO;
import com.example.cprv.service.ProjectTemplateService;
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
@RequestMapping("/api/project-templates")
@Tag(name = "Project Templates", description = "Project template management APIs")
public class ProjectTemplateController {
    
    private final ProjectTemplateService projectTemplateService;
    
    public ProjectTemplateController(ProjectTemplateService projectTemplateService) {
        this.projectTemplateService = projectTemplateService;
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create project template", description = "Create a new project template")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Template created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<ProjectTemplateDTO> createTemplate(@Valid @RequestBody CreateProjectTemplateDTO dto) {
        ProjectTemplateDTO template = projectTemplateService.createTemplate(dto);
        return ResponseEntity.ok(template);
    }
    
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Get all project templates", description = "Retrieve all project templates")
    public ResponseEntity<List<ProjectTemplateDTO>> getAllTemplates() {
        List<ProjectTemplateDTO> templates = projectTemplateService.getAllTemplates();
        return ResponseEntity.ok(templates);
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Get template by ID", description = "Retrieve a specific template by ID")
    public ResponseEntity<ProjectTemplateDTO> getTemplateById(@Parameter(description = "Template ID") @PathVariable Long id) {
        ProjectTemplateDTO template = projectTemplateService.getTemplateById(id);
        return ResponseEntity.ok(template);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update project template", description = "Update an existing project template")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Template updated successfully"),
            @ApiResponse(responseCode = "404", description = "Template not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<ProjectTemplateDTO> updateTemplate(
            @Parameter(description = "Template ID") @PathVariable Long id,
            @Valid @RequestBody CreateProjectTemplateDTO dto) {
        ProjectTemplateDTO template = projectTemplateService.updateTemplate(id, dto);
        return ResponseEntity.ok(template);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete project template", description = "Delete a project template")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Template deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Template not found"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<Void> deleteTemplate(@Parameter(description = "Template ID") @PathVariable Long id) {
        projectTemplateService.deleteTemplate(id);
        return ResponseEntity.noContent().build();
    }
}
