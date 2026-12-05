package com.bank.account.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Builder
@Data
public class AccountDto {
    private String accountNumber;
    private BigDecimal balance;
    private String status;
}
