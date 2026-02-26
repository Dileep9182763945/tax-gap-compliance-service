package com.advintek.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.advintek.domain.TaxComputationEntity;
import com.advintek.domain.TransactionEntity;
import com.advintek.enums.ComplianceStatus;
import com.advintek.repository.TaxComputationRepository;

@Service
public class TaxComputationService {

    private final TaxComputationRepository repository;
    private final AuditLogService auditLogService;

    public TaxComputationService(TaxComputationRepository repository,
                                 AuditLogService auditLogService) {
        this.repository = repository;
        this.auditLogService = auditLogService;
    }

    public void compute(TransactionEntity transaction) {

        TaxComputationEntity computation = new TaxComputationEntity();
        computation.setTransactionId(transaction.getTransactionId());

        // Missing reported tax → NON_COMPLIANT
        if (transaction.getReportedTax() == null) {
            computation.setComplianceStatus(ComplianceStatus.NON_COMPLIANT);
            repository.save(computation);

            auditLogService.log(
                    "TAX_COMPUTATION",
                    transaction.getTransactionId(),
                    "{\"reason\":\"reportedTax missing\"}"
            );
            return;
        }

        BigDecimal expectedTax =
                transaction.getAmount().multiply(transaction.getTaxRate());

        BigDecimal taxGap =
                expectedTax.subtract(transaction.getReportedTax());

        computation.setExpectedTax(expectedTax);
        computation.setTaxGap(taxGap);

        // Compliance rules
        BigDecimal absGap = taxGap.abs();

        if (absGap.compareTo(BigDecimal.ONE) <= 0) {
            computation.setComplianceStatus(ComplianceStatus.COMPLIANT);
        } else if (taxGap.compareTo(BigDecimal.ONE) > 0) {
            computation.setComplianceStatus(ComplianceStatus.UNDERPAID);
        } else {
            computation.setComplianceStatus(ComplianceStatus.OVERPAID);
        }

        repository.save(computation);

        auditLogService.log(
                "TAX_COMPUTATION",
                transaction.getTransactionId(),
                String.format(
                        "{\"expectedTax\":%s,\"taxGap\":%s,\"status\":\"%s\"}",
                        expectedTax, taxGap, computation.getComplianceStatus()
                )
        );
    }
}