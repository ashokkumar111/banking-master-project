package com.bank.costomer.dto;

import lombok.Data;

@Data
public class PanVerifyRequest {
    private String pan;
    private String consent;
    private String reason;
}
