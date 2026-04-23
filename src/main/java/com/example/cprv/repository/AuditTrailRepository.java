package com.example.cprv.repository;

import com.example.cprv.entity.AuditTrail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuditTrailRepository extends JpaRepository<AuditTrail, Long> {
    
    List<AuditTrail> findByUserIdOrderByTimestampDesc(String userId);
    
    List<AuditTrail> findByEntityTypeOrderByTimestampDesc(String entityType);
    
    List<AuditTrail> findByActionOrderByTimestampDesc(String action);
    
    @org.springframework.data.jpa.repository.Query("SELECT a FROM AuditTrail a WHERE a.timestamp BETWEEN :startDate AND :endDate ORDER BY a.timestamp DESC")
    List<AuditTrail> findByTimestampBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    List<AuditTrail> findTop100ByOrderByTimestampDesc();
}
