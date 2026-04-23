package com.example.cprv.service;

import com.example.cprv.dto.CreateTaskDTO;
import com.example.cprv.dto.TaskDTO;
import com.example.cprv.dto.UpdateTaskDTO;
import com.example.cprv.entity.Project;
import com.example.cprv.entity.Task;
import com.example.cprv.entity.User;
import com.example.cprv.enums.TaskPriority;
import com.example.cprv.enums.TaskStatus;
import com.example.cprv.repository.ProjectRepository;
import com.example.cprv.repository.TaskRepository;
import com.example.cprv.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {
    
    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    
    public TaskService(TaskRepository taskRepository, ProjectRepository projectRepository,
                       UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }
    
    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public TaskDTO getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        return convertToDTO(task);
    }
    
    public List<TaskDTO> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TaskDTO> getTasksByDeveloper(Long developerId) {
        return taskRepository.findByAssignedDeveloperId(developerId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TaskDTO> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TaskDTO> getTasksByPriority(TaskPriority priority) {
        return taskRepository.findByPriority(priority).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TaskDTO> getTasksByProjectAndStatus(Long projectId, TaskStatus status) {
        return taskRepository.findByProjectIdAndStatus(projectId, status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public TaskDTO createTask(CreateTaskDTO dto) {
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));
        
        User assignedDeveloper = null;
        if (dto.getAssignedDeveloperId() != null) {
            assignedDeveloper = userRepository.findById(dto.getAssignedDeveloperId())
                    .orElseThrow(() -> new RuntimeException("Developer not found"));
        }
        
        Task task = new Task();
        task.setTaskName(dto.getTaskName());
        task.setProject(project);
        task.setAssignedDeveloper(assignedDeveloper);
        task.setStatus(dto.getStatus() != null ? dto.getStatus() : TaskStatus.TODO);
        task.setPriority(dto.getPriority() != null ? dto.getPriority() : TaskPriority.MEDIUM);
        task.setDeadline(dto.getDeadline());
        task.setDescription(dto.getDescription());
        task.setCreatedAt(java.time.LocalDateTime.now().toString());
        task.setUpdatedAt(java.time.LocalDateTime.now().toString());
        
        Task savedTask = taskRepository.save(task);
        
        updateProjectProgress(dto.getProjectId());
        
        return convertToDTO(savedTask);
    }
    
    public TaskDTO updateTask(Long id, UpdateTaskDTO dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        if (dto.getTaskName() != null) {
            task.setTaskName(dto.getTaskName());
        }
        if (dto.getAssignedDeveloperId() != null) {
            User developer = userRepository.findById(dto.getAssignedDeveloperId())
                    .orElseThrow(() -> new RuntimeException("Developer not found"));
            task.setAssignedDeveloper(developer);
        }
        if (dto.getStatus() != null) {
            task.setStatus(dto.getStatus());
        }
        if (dto.getPriority() != null) {
            task.setPriority(dto.getPriority());
        }
        if (dto.getDeadline() != null) {
            task.setDeadline(dto.getDeadline());
        }
        if (dto.getDescription() != null) {
            task.setDescription(dto.getDescription());
        }
        
        task.setUpdatedAt(java.time.LocalDateTime.now().toString());
        Task savedTask = taskRepository.save(task);
        
        updateProjectProgress(task.getProject().getId());
        
        return convertToDTO(savedTask);
    }
    
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        Long projectId = task.getProject().getId();
        taskRepository.delete(task);
        updateProjectProgress(projectId);
    }
    
    private void updateProjectProgress(Long projectId) {
        List<Task> tasks = taskRepository.findByProjectId(projectId);
        if (tasks.isEmpty()) {
            return;
        }
        
        long totalTasks = tasks.size();
        long completedTasks = tasks.stream()
                .filter(t -> t.getStatus() == TaskStatus.DONE)
                .count();
        
        int progress = (int) ((completedTasks * 100) / totalTasks);
        
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        project.setProgress(progress);
        project.setUpdatedAt(java.time.LocalDateTime.now().toString());
        projectRepository.save(project);
    }
    
    private TaskDTO convertToDTO(Task task) {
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
}
