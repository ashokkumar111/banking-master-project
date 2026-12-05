package com.bank.costomer.dto;

import lombok.Data;

@Data
public class CustomerDto {
    private Long id;
    private String status;
    private String kycStatus;
}
