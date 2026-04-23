package com.example.cprv.repository;

import com.example.cprv.entity.ResourceAllocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceAllocationRepository extends JpaRepository<ResourceAllocation, Long> {
    
    List<ResourceAllocation> findByUserId(Long userId);
    
    List<ResourceAllocation> findByProjectId(Long projectId);
    
    List<ResourceAllocation> findByUserIdAndProjectId(Long userId, Long projectId);
    
    List<ResourceAllocation> findByStatus(Boolean status);
}
