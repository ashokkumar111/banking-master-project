package com.bank.account.dto;

import com.bank.account.enumrate.AccountType;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateAccountRequest {
    private AccountType accountType;
    private BigDecimal initialDeposit;

}
