package com.bank.transaction.dto;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class AccountDto {
    private String accountNumber;
    private BigDecimal balance;
    private String status;
}
