package com.example.cprv.service;

import com.example.cprv.dto.AuditTrailDTO;
import com.example.cprv.entity.AuditTrail;
import com.example.cprv.repository.AuditTrailRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AuditTrailService {
    
    private final AuditTrailRepository auditTrailRepository;
    
    public AuditTrailService(AuditTrailRepository auditTrailRepository) {
        this.auditTrailRepository = auditTrailRepository;
    }
    
    public AuditTrailDTO logAudit(String userId, String userName, String action, String entityType, String entityId, String oldValue, String newValue, String ipAddress) {
        AuditTrail auditTrail = new AuditTrail();
        auditTrail.setUserId(userId);
        auditTrail.setUserName(userName);
        auditTrail.setAction(action);
        auditTrail.setEntityType(entityType);
        auditTrail.setEntityId(entityId);
        auditTrail.setOldValue(oldValue);
        auditTrail.setNewValue(newValue);
        auditTrail.setIpAddress(ipAddress);
        
        AuditTrail savedTrail = auditTrailRepository.save(auditTrail);
        return convertToDTO(savedTrail);
    }
    
    public List<AuditTrailDTO> getAllAuditLogs() {
        return auditTrailRepository.findTop100ByOrderByTimestampDesc().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<AuditTrailDTO> getAuditLogsByUser(String userId) {
        return auditTrailRepository.findByUserIdOrderByTimestampDesc(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<AuditTrailDTO> getAuditLogsByEntityType(String entityType) {
        return auditTrailRepository.findByEntityTypeOrderByTimestampDesc(entityType).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<AuditTrailDTO> getAuditLogsByAction(String action) {
        return auditTrailRepository.findByActionOrderByTimestampDesc(action).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<AuditTrailDTO> getAuditLogsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return auditTrailRepository.findByTimestampBetween(startDate, endDate).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    private AuditTrailDTO convertToDTO(AuditTrail auditTrail) {
        return new AuditTrailDTO(
                auditTrail.getId(),
                auditTrail.getUserId(),
                auditTrail.getUserName(),
                auditTrail.getAction(),
                auditTrail.getEntityType(),
                auditTrail.getEntityId(),
                auditTrail.getOldValue(),
                auditTrail.getNewValue(),
                auditTrail.getIpAddress(),
                auditTrail.getTimestamp().toString()
        );
    }
}
