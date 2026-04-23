package com.example.cprv.service;

import com.example.cprv.dto.ProjectDTO;
import com.example.cprv.dto.ResourceAllocationDTO;
import com.example.cprv.dto.TaskDTO;
import com.example.cprv.entity.Client;
import com.example.cprv.repository.ClientRepository;
import com.example.cprv.repository.ProjectRepository;
import com.example.cprv.repository.ResourceAllocationRepository;
import com.example.cprv.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ClientDashboardService {
    
    private final ClientRepository clientRepository;
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final ResourceAllocationRepository resourceAllocationRepository;
    
    public ClientDashboardService(ClientRepository clientRepository, ProjectRepository projectRepository,
                                   TaskRepository taskRepository, ResourceAllocationRepository resourceAllocationRepository) {
        this.clientRepository = clientRepository;
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.resourceAllocationRepository = resourceAllocationRepository;
    }
    
    public Map<String, Object> getClientDashboard(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        
        List<ProjectDTO> projects = projectRepository.findByClientId(clientId).stream()
                .map(this::convertProjectToDTO)
                .collect(Collectors.toList());
        
        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("clientName", client.getClientName());
        dashboard.put("companyName", client.getCompanyName());
        dashboard.put("projects", projects);
        dashboard.put("totalProjects", projects.size());
        dashboard.put("activeProjects", projects.stream().filter(p -> p.getStatus().name().equals("IN_PROGRESS")).count());
        dashboard.put("completedProjects", projects.stream().filter(p -> p.getStatus().name().equals("COMPLETED")).count());
        
        return dashboard;
    }
    
    public Map<String, Object> getProjectDetails(Long projectId) {
        var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        List<TaskDTO> tasks = taskRepository.findByProjectId(projectId).stream()
                .map(this::convertTaskToDTO)
                .collect(Collectors.toList());
        
        List<ResourceAllocationDTO> resources = resourceAllocationRepository.findByProjectId(projectId).stream()
                .map(this::convertAllocationToDTO)
                .collect(Collectors.toList());
        
        Map<String, Object> details = new HashMap<>();
        details.put("project", convertProjectToDTO(project));
        details.put("tasks", tasks);
        details.put("totalTasks", tasks.size());
        details.put("completedTasks", tasks.stream().filter(t -> t.getStatus().name().equals("DONE")).count());
        details.put("inProgressTasks", tasks.stream().filter(t -> t.getStatus().name().equals("IN_PROGRESS")).count());
        details.put("resources", resources);
        details.put("totalResources", resources.size());
        
        return details;
    }
    
    public Map<String, Object> getProjectProgress(Long projectId) {
        var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        List<TaskDTO> tasks = taskRepository.findByProjectId(projectId).stream()
                .map(this::convertTaskToDTO)
                .collect(Collectors.toList());
        
        Map<String, Object> progress = new HashMap<>();
        progress.put("projectId", projectId);
        progress.put("projectName", project.getProjectName());
        progress.put("overallProgress", project.getProgress());
        progress.put("totalTasks", tasks.size());
        progress.put("completedTasks", tasks.stream().filter(t -> t.getStatus().name().equals("DONE")).count());
        progress.put("inProgressTasks", tasks.stream().filter(t -> t.getStatus().name().equals("IN_PROGRESS")).count());
        progress.put("todoTasks", tasks.stream().filter(t -> t.getStatus().name().equals("TODO")).count());
        progress.put("testingTasks", tasks.stream().filter(t -> t.getStatus().name().equals("TESTING")).count());
        
        return progress;
    }
    
    public Map<String, Object> getClientReport(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        
        List<ProjectDTO> projects = projectRepository.findByClientId(clientId).stream()
                .map(this::convertProjectToDTO)
                .collect(Collectors.toList());
        
        int totalTasks = 0;
        int completedTasks = 0;
        int totalResources = 0;
        
        for (var project : projects) {
            List<TaskDTO> tasks = taskRepository.findByProjectId(project.getId()).stream()
                    .map(this::convertTaskToDTO)
                    .collect(Collectors.toList());
            totalTasks += tasks.size();
            completedTasks += tasks.stream().filter(t -> t.getStatus().name().equals("DONE")).count();
            
            List<ResourceAllocationDTO> resources = resourceAllocationRepository.findByProjectId(project.getId()).stream()
                    .map(this::convertAllocationToDTO)
                    .collect(Collectors.toList());
            totalResources += resources.size();
        }
        
        Map<String, Object> report = new HashMap<>();
        report.put("clientName", client.getClientName());
        report.put("companyName", client.getCompanyName());
        report.put("totalProjects", projects.size());
        report.put("totalTasks", totalTasks);
        report.put("completedTasks", completedTasks);
        report.put("taskCompletionRate", totalTasks > 0 ? (completedTasks * 100) / totalTasks : 0);
        report.put("totalResources", totalResources);
        report.put("projects", projects);
        
        return report;
    }
    
    private ProjectDTO convertProjectToDTO(com.example.cprv.entity.Project project) {
        return new ProjectDTO(
                project.getId(),
                project.getProjectName(),
                project.getClient().getId(),
                project.getClient().getCompanyName(),
                project.getStartDate(),
                project.getEndDate(),
                project.getStatus(),
                project.getTechnologyStack(),
                project.getDescription(),
                project.getProgress(),
                project.getCreatedAt(),
                project.getUpdatedAt()
        );
    }
    
    private TaskDTO convertTaskToDTO(com.example.cprv.entity.Task task) {
        return new TaskDTO(
                task.getId(),
                task.getTaskName(),
                task.getProject().getId(),
                task.getProject().getProjectName(),
                task.getAssignedDeveloper() != null ? task.getAssignedDeveloper().getId() : null,
                task.getAssignedDeveloper() != null ? task.getAssignedDeveloper().getName() : null,
                task.getStatus(),
                task.getPriority(),
                task.getDeadline(),
                task.getDescription(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
    
    private ResourceAllocationDTO convertAllocationToDTO(com.example.cprv.entity.ResourceAllocation allocation) {
        return new ResourceAllocationDTO(
                allocation.getId(),
                allocation.getUser().getId(),
                allocation.getUser().getName(),
                allocation.getProject().getId(),
                allocation.getProject().getProjectName(),
                allocation.getRoleInProject(),
                allocation.getAllocationPercentage(),
                allocation.getStatus(),
                allocation.getCreatedAt(),
                allocation.getUpdatedAt()
        );
    }
}
