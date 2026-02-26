package com.advintek.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.advintek.domain.TransactionEntity;
import com.advintek.dto.TransactionRequest;
import com.advintek.dto.TransactionUploadResponse;
import com.advintek.enums.TransactionType;
import com.advintek.enums.ValidationStatus;
import com.advintek.repository.TransactionRepository;

@Service
public class TransactionIngestionService {

    private final TransactionRepository repository;
    private final TransactionValidationService validationService;
    private final TaxComputationService taxComputationService;
    private final AuditLogService auditLogService;
    private final RuleEngineService ruleEngineService;

    public TransactionIngestionService(TransactionRepository repository,
            TransactionValidationService validationService,
            TaxComputationService taxComputationService,
            AuditLogService auditLogService,
            RuleEngineService ruleEngineService) {
    	 	this.repository = repository;
    	    this.validationService = validationService;
    	    this.taxComputationService = taxComputationService;
    	    this.auditLogService = auditLogService;
    	    this.ruleEngineService = ruleEngineService;
    }

    public List<TransactionUploadResponse> ingest(List<TransactionRequest> requests) {

        List<TransactionUploadResponse> responses = new ArrayList<>();

        for (TransactionRequest request : requests) {

            TransactionEntity entity = new TransactionEntity();
            entity.setTransactionId(request.transactionId);
            entity.setCustomerId(request.customerId);
            entity.setAmount(request.amount);
            entity.setTaxRate(request.taxRate);
            entity.setReportedTax(request.reportedTax);

            String error = validationService.validate(request);

            if (error != null) {
                entity.setValidationStatus(ValidationStatus.FAILURE);
                entity.setFailureReason(error);
            } else {
                entity.setValidationStatus(ValidationStatus.SUCCESS);
                entity.setDate(LocalDate.parse(request.date));
                entity.setTransactionType(TransactionType.valueOf(request.transactionType));
            }

            repository.save(entity);

            auditLogService.log(
                    "INGESTION",
                    entity.getTransactionId(),
                    "{\"validationStatus\":\"" + entity.getValidationStatus() + "\"}"
            );

            if (entity.getValidationStatus() == ValidationStatus.SUCCESS) {
                taxComputationService.compute(entity);
                ruleEngineService.execute(entity);
            } 
            
            TransactionUploadResponse response = new TransactionUploadResponse();
            response.transactionId = request.transactionId;
            response.status = entity.getValidationStatus().name();
            response.message = error == null ? "Accepted" : error;

            responses.add(response);
        }

        return responses;
    }
}