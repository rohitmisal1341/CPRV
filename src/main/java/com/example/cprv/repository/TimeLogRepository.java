package com.example.cprv.repository;

import com.example.cprv.entity.TimeLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TimeLogRepository extends JpaRepository<TimeLog, Long> {
    
    List<TimeLog> findByTaskId(Long taskId);
    
    List<TimeLog> findByUserId(Long userId);
    
    List<TimeLog> findByTaskIdOrderByStartTimeDesc(Long taskId);
    
    List<TimeLog> findByUserIdAndStartTimeBetween(Long userId, LocalDateTime startDate, LocalDateTime endDate);
}
