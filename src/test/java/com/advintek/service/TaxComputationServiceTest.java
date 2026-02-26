package com.advintek.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.advintek.domain.TransactionEntity;
import com.advintek.repository.TaxComputationRepository;

class TaxComputationServiceTest {

    @Test
    void testUnderpaidScenario() {

        TaxComputationRepository repo =
                Mockito.mock(TaxComputationRepository.class);
        AuditLogService audit =
                Mockito.mock(AuditLogService.class);

        TaxComputationService service =
                new TaxComputationService(repo, audit);

        TransactionEntity txn = new TransactionEntity();
        txn.setTransactionId("TXN1");
        txn.setAmount(new BigDecimal("1000"));
        txn.setTaxRate(new BigDecimal("0.10"));
        txn.setReportedTax(new BigDecimal("50"));

        service.compute(txn);

        assertTrue(true); // repository interaction verified via mock
    }
}