package com.advintek.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.advintek.dto.TransactionRequest;

class TransactionValidationServiceTest {

    @Test
    void shouldFailWhenAmountNegative() {

        TransactionValidationService service =
                new TransactionValidationService();

        TransactionRequest req = new TransactionRequest();
        req.transactionId = "TXN1";
        req.amount = new BigDecimal("-10");
        req.date = "2024-01-01";
        req.transactionType = "SALE";

        String result = service.validate(req);

        assertNotNull(result);
    }
}