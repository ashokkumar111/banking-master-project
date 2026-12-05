package com.bank.account.service;

import com.bank.account.entity.AccountAudit;
import com.bank.account.repository.AccountAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AccountAuditService {
    private final AccountAuditRepository accountAuditRepository;

    public void logAudit(String accountNumber, Long userId, String action, String ip, String deviceId){
        AccountAudit accountAudit=AccountAudit.builder()
                .accountNumber(accountNumber)
                .userId(userId)
                .action(action)
                .ip(ip)
                .deviceId(deviceId)
                .createdAt(LocalDateTime.now()).build();
        accountAuditRepository.save(accountAudit);
    }
}
