package com.bank.account.dto;

import com.bank.account.enumrate.AccountStatus;
import com.bank.account.enumrate.AccountType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class AccountResponse {
    private String accountNumber;
    private AccountType accountType;
    private BigDecimal balance;
    private AccountStatus accountStatus;
}
