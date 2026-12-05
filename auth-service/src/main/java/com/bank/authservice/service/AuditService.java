package com.bank.authservice.service;

import com.bank.authservice.audit.LoginAuditEntity;
import com.bank.authservice.repository.LoginAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditService {
    private final LoginAuditRepository loginAuditRepository;

    public void logSuccess(String name,String ip){
        loginAuditRepository.save(LoginAuditEntity.builder()
                .name(name)
                .success(true)
                .ipAddress(ip)
                .loginTime(LocalDateTime.now())
                .build());
    }

    public void logFailure(String name,String ip,String reason){
        loginAuditRepository.save(LoginAuditEntity.builder()
                .name(name)
                .success(false)
                .ipAddress(ip)
                .loginTime(LocalDateTime.now())
                .reason(reason)
                .build());

    }
}
