package com.bank.transaction.audit;

import com.bank.transaction.entity.TransactionAudit;
import com.bank.transaction.repository.TransactionAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransactionAuditService {
    private final TransactionAuditRepository transactionAuditRepository;
    public void log(String txnId,Long userId, String action, String ip,String deviceId){
        transactionAuditRepository.save(TransactionAudit.builder()
                .txnId(txnId)
                .userId(userId)
                .action(action)
                .ip(ip)
                .deviceId(deviceId)
                .createdAt(LocalDateTime.now()).build());
    }
}
