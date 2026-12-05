package com.bank.costomer.controller;

import com.bank.costomer.dto.CustomerDto;
import com.bank.costomer.dto.CustomerRequest;
import com.bank.costomer.dto.CustomerResponse;
import com.bank.costomer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public CustomerResponse create(@RequestBody CustomerRequest request) {
        System.out.println("CustomerRequest=====----" + request.getName());
        return customerService.create(request);
    }

    @GetMapping("/internal")  /** This method will call from account micro-service.**/
    public CustomerDto getByUserId(@RequestParam("userId") Long userId) {
        return customerService.getByUserId(userId);
    }
}
