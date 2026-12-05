package com.bank.costomer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerRequest {
    @NotBlank(message = "Name is required") //it will check:- null,empty,space
    private String name;
    @NotBlank(message = "phone is required")
    private String phoneNumber;
    @Email(message = "Invalid email")
    private String email;

}
