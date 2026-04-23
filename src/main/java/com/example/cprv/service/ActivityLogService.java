package com.example.cprv.service;

import com.example.cprv.dto.ActivityLogDTO;
import com.example.cprv.entity.ActivityLog;
import com.example.cprv.repository.ActivityLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ActivityLogService {
    
    private final ActivityLogRepository activityLogRepository;
    
    public ActivityLogService(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }
    
    public ActivityLogDTO logActivity(String userId, String userName, String action, String entityType, String entityId, String details, String ipAddress) {
        ActivityLog log = new ActivityLog();
        log.setUserId(userId);
        log.setUserName(userName);
        log.setAction(action);
        log.setEntityType(entityType);
        log.setEntityId(entityId);
        log.setDetails(details);
        log.setIpAddress(ipAddress);
        
        ActivityLog savedLog = activityLogRepository.save(log);
        return convertToDTO(savedLog);
    }
    
    public List<ActivityLogDTO> getAllLogs() {
        return activityLogRepository.findTop50ByOrderByTimestampDesc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ActivityLogDTO> getLogsByUser(String userId) {
        return activityLogRepository.findByUserIdOrderByTimestampDesc(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ActivityLogDTO> getLogsByEntityType(String entityType) {
        return activityLogRepository.findByEntityTypeOrderByTimestampDesc(entityType).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ActivityLogDTO> getLogsByAction(String action) {
        return activityLogRepository.findByActionOrderByTimestampDesc(action).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<ActivityLogDTO> getLogsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return activityLogRepository.findByTimestampBetween(startDate, endDate).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private ActivityLogDTO convertToDTO(ActivityLog log) {
        return new ActivityLogDTO(
                log.getId(),
                log.getUserId(),
                log.getUserName(),
                log.getAction(),
                log.getEntityType(),
                log.getEntityId(),
                log.getDetails(),
                log.getTimestamp().toString(),
                log.getIpAddress()
        );
    }
}
