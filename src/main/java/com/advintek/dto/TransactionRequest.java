package com.advintek.dto;

import java.math.BigDecimal;

public class TransactionRequest {

    public String transactionId;
    public String date;
    public String customerId;
    public BigDecimal amount;
    public BigDecimal taxRate;
    public BigDecimal reportedTax;
    public String transactionType;
}