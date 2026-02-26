package com.advintek.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.advintek.domain.AuditLogEntity;
import com.advintek.repository.AuditLogRepository;

@Service
public class AuditLogService {

    private final AuditLogRepository repository;

    public AuditLogService(AuditLogRepository repository) {
        this.repository = repository;
    }

    public void log(String eventType,
                    String transactionId,
                    String detailJson) {

        AuditLogEntity log = new AuditLogEntity();
        log.setEventType(eventType);
        log.setTransactionId(transactionId);
        log.setTimestamp(LocalDateTime.now());
        log.setDetailJson(detailJson);

        repository.save(log);
    }
}