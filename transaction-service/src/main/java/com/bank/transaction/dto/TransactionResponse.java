package com.bank.transaction.dto;
import com.bank.transaction.enumrator.TransactionStatus;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class TransactionResponse {
    private String txnId;
    private TransactionStatus transactionStatus;
    private BigDecimal amount;
}
