package com.example.cprv.service;

import com.example.cprv.dto.CreateTimeLogDTO;
import com.example.cprv.dto.TimeLogDTO;
import com.example.cprv.entity.Task;
import com.example.cprv.entity.TimeLog;
import com.example.cprv.entity.User;
import com.example.cprv.repository.TaskRepository;
import com.example.cprv.repository.TimeLogRepository;
import com.example.cprv.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TimeLogService {
    
    private final TimeLogRepository timeLogRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    
    public TimeLogService(TimeLogRepository timeLogRepository, TaskRepository taskRepository, UserRepository userRepository) {
        this.timeLogRepository = timeLogRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }
    
    public TimeLogDTO createTimeLog(CreateTimeLogDTO dto) {
        Task task = taskRepository.findById(dto.getTaskId())
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        TimeLog timeLog = new TimeLog();
        timeLog.setTask(task);
        timeLog.setUser(user);
        timeLog.setDescription(dto.getDescription());
        
        LocalDateTime startTime = dto.getStartTime() != null ? LocalDateTime.parse(dto.getStartTime()) : LocalDateTime.now();
        timeLog.setStartTime(startTime);
        
        if (dto.getEndTime() != null) {
            LocalDateTime endTime = LocalDateTime.parse(dto.getEndTime());
            timeLog.setEndTime(endTime);
            long duration = ChronoUnit.MINUTES.between(startTime, endTime);
            timeLog.setDurationMinutes(duration);
        }
        
        TimeLog savedLog = timeLogRepository.save(timeLog);
        return convertToDTO(savedLog);
    }
    
    public TimeLogDTO stopTimeLog(Long id) {
        TimeLog timeLog = timeLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Time log not found"));
        
        if (timeLog.getEndTime() != null) {
            throw new RuntimeException("Time log already stopped");
        }
        
        LocalDateTime endTime = LocalDateTime.now();
        timeLog.setEndTime(endTime);
        long duration = ChronoUnit.MINUTES.between(timeLog.getStartTime(), endTime);
        timeLog.setDurationMinutes(duration);
        
        TimeLog savedLog = timeLogRepository.save(timeLog);
        return convertToDTO(savedLog);
    }
    
    public List<TimeLogDTO> getTimeLogsByTask(Long taskId) {
        return timeLogRepository.findByTaskIdOrderByStartTimeDesc(taskId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TimeLogDTO> getTimeLogsByUser(Long userId) {
        return timeLogRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public void deleteTimeLog(Long id) {
        timeLogRepository.deleteById(id);
    }
    
    private TimeLogDTO convertToDTO(TimeLog timeLog) {
        return new TimeLogDTO(
                timeLog.getId(),
                timeLog.getTask() != null ? timeLog.getTask().getId() : null,
                timeLog.getTask() != null ? timeLog.getTask().getTaskName() : null,
                timeLog.getUser() != null ? timeLog.getUser().getId() : null,
                timeLog.getUser() != null ? timeLog.getUser().getName() : null,
                timeLog.getDescription(),
                timeLog.getStartTime() != null ? timeLog.getStartTime().toString() : null,
                timeLog.getEndTime() != null ? timeLog.getEndTime().toString() : null,
                timeLog.getDurationMinutes(),
                timeLog.getCreatedAt().toString()
        );
    }
}
