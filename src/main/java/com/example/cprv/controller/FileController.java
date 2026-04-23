package com.example.cprv.controller;

import com.example.cprv.dto.FileDTO;
import com.example.cprv.entity.File;
import com.example.cprv.service.FileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/files")
@Tag(name = "Files", description = "File management APIs")
public class FileController {
    
    private final FileService fileService;
    
    public FileController(FileService fileService) {
        this.fileService = fileService;
    }
    
    @PostMapping("/upload")
    @Operation(summary = "Upload file", description = "Upload a file to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "File uploaded successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid file"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<FileDTO> uploadFile(
            @Parameter(description = "File to upload") @RequestParam("file") MultipartFile file,
            @Parameter(description = "Project ID") @RequestParam("projectId") Long projectId,
            @Parameter(description = "Description") @RequestParam(value = "description", required = false) String description
    ) {
        FileDTO fileDTO = fileService.uploadFile(file, projectId, description);
        return ResponseEntity.ok(fileDTO);
    }
    
    @GetMapping("/project/{projectId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT')")
    @Operation(summary = "Get files by project", description = "Retrieve all files for a specific project")
    public ResponseEntity<List<FileDTO>> getFilesByProject(@PathVariable Long projectId) {
        List<FileDTO> files = fileService.getFilesByProject(projectId);
        return ResponseEntity.ok(files);
    }
    
    @GetMapping("/{id}/download")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT')")
    @Operation(summary = "Download file", description = "Download a file by ID")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long id) {
        File file = fileService.getFileById(id);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=\"" + file.getFileName() + "\"")
                .body(file.getFileData());
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Delete file", description = "Delete a file by ID")
    public ResponseEntity<Void> deleteFile(@PathVariable Long id) {
        fileService.deleteFile(id);
        return ResponseEntity.noContent().build();
    }
}
