package com.bank.costomer.dto;

import com.bank.costomer.enums.CustomerStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerResponse {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private CustomerStatus customerStatus;
}
