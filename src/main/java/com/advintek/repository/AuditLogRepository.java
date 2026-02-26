package com.advintek.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.advintek.domain.AuditLogEntity;

public interface AuditLogRepository
        extends JpaRepository<AuditLogEntity, Long> {
}
