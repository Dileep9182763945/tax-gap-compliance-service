package com.advintek.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import org.springframework.stereotype.Service;

import com.advintek.dto.TransactionRequest;

@Service
public class TransactionValidationService {

    public String validate(TransactionRequest request) {

        if (request.transactionId == null)
            return "transactionId is missing";

        if (request.amount == null || request.amount.signum() <= 0)
            return "amount must be greater than zero";

        if (request.transactionType == null)
            return "transactionType is missing";

        try {
            LocalDate.parse(request.date);
        } catch (DateTimeParseException e) {
            return "Invalid date format";
        }

        return null; // VALID
    }
}