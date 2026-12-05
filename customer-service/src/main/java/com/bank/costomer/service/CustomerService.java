package com.bank.costomer.service;

import com.bank.costomer.dto.CustomerDto;
import com.bank.costomer.dto.CustomerRequest;
import com.bank.costomer.dto.CustomerResponse;
import com.bank.costomer.entity.Customer;
import com.bank.costomer.entity.KycDetails;
import com.bank.costomer.enums.CustomerStatus;
import com.bank.costomer.exceptions.ResourceNotFoundException;
import com.bank.costomer.repository.CustomerRepository;
import com.bank.costomer.repository.KycRepository;
import com.bank.costomer.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final KycRepository kycRepository;

    public CustomerResponse create(CustomerRequest customerRequest) {
        Long userId = SecurityUtils.getUserId();
        customerRepository.findByUserIdAndIsDeletedFalse(userId).ifPresent(c -> {
            throw new RuntimeException("Customer already exist");
        });
        Customer customer = Customer.builder()
                .name(customerRequest.getName())
                .email(customerRequest.getEmail())
                .phoneNumber(customerRequest.getPhoneNumber())

                .userId(userId)
                .createdBy(SecurityUtils.getUserName())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())

                .customerStatus(CustomerStatus.PENDING).build();
        return mapToResponse(customerRepository.save(customer));
    }

    public CustomerResponse getData(Long id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        return mapToResponse(customer);
    }

    private CustomerResponse mapToResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .phoneNumber(customer.getPhoneNumber())
                .customerStatus(customer.getCustomerStatus()).build();
    }

    public CustomerDto getByUserId(Long userId) {
        Customer customer = customerRepository.findByUserIdAndIsDeletedFalse(userId).orElseThrow(() -> new RuntimeException("Customer not found"));
        KycDetails kycDetails = kycRepository.findByCustomerId(customer.getId()).orElseThrow(() -> new RuntimeException("Customer not found"));
        return mapToDto(customer, kycDetails);
    }

    private CustomerDto mapToDto(Customer customer, KycDetails kycDetails) {
        CustomerDto dto = new CustomerDto();
        dto.setId(customer.getId());
        dto.setStatus(customer.getCustomerStatus().name());
        dto.setKycStatus(kycDetails.getKycStatus().name());
        return dto;
    }
}
