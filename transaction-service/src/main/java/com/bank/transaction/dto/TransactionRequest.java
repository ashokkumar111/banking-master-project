package com.bank.transaction.dto;

import com.bank.transaction.enumrator.TransactionType;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionRequest {
    private String referenceId;  //this is use for idempotency
    private String accountNumber;
    private BigDecimal amount;
    private TransactionType transactionType;
}
