package com.bank.transaction.service;

import com.bank.transaction.audit.TransactionAuditService;
import com.bank.transaction.client.AccountClient;
import com.bank.transaction.dto.AccountDto;
import com.bank.transaction.dto.BalanceUpdateRequest;
import com.bank.transaction.dto.TransactionRequest;
import com.bank.transaction.dto.TransactionResponse;
import com.bank.transaction.entity.Transaction;
import com.bank.transaction.enumrator.TransactionStatus;
import com.bank.transaction.enumrator.TransactionType;
import com.bank.transaction.repository.TransactionRepository;
import com.bank.transaction.resilience.AccountProtectionService;
import com.bank.transaction.utils.SecurityUtil;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountClient accountClient;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final TransactionAuditService transactionAuditService;
    private final AccountProtectionService accountProtectionService;

    @Transactional
    public TransactionResponse process(TransactionRequest request, String ip, String deviceId) {
        Long userId = SecurityUtil.getUserId();
      /** here implement idempotency**/
       Optional<Transaction> existingTxn = transactionRepository.findByReferenceId(request.getReferenceId());
       if (existingTxn.isPresent()){
           Transaction existing=existingTxn.get();
           return map(existing);
       }
        String txnId = UUID.randomUUID().toString();
        Transaction transaction = Transaction.builder()
                .txnId(txnId)
                .referenceId(request.getReferenceId())
                .accountNumber(request.getAccountNumber())
                .transactionType(request.getTransactionType())
                .amount(request.getAmount())
                .transactionStatus(TransactionStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        transactionRepository.save(transaction);

        try {
              //AccountDto account = accountClient.getAccount(request.getAccountNumber());
               AccountDto account = getAccountWithProtection(request.getAccountNumber());
             // AccountDto account = accountProtectionService.getAccountWithProtection(request.getAccountNumber()).join();

            if ("BLOCKED".equals(account.getStatus())) {
                throw new RuntimeException("Account blocked");
            }
            if (request.getAmount().compareTo(BigDecimal.valueOf(50000)) > 0) { //that is mean amount jo ayega 50k se jyada hai
                throw new RuntimeException("Limit exceeded");
            }
            if (request.getTransactionType() == TransactionType.DEBIT && account.getBalance().compareTo(request.getAmount()) < 0) {
                throw new RuntimeException("Insufficient balance");
            }

            BigDecimal newBalance = request.getTransactionType() == TransactionType.DEBIT
                    ? account.getBalance().subtract(request.getAmount())
                    : account.getBalance().add(request.getAmount());
            accountClient.updateBalance(new BalanceUpdateRequest(request.getAccountNumber(), newBalance,request.getTransactionType().name()));
            //updateBalanceWithProtection(new BalanceUpdateRequest(request.getAccountNumber(), newBalance,request.getTransactionType().name()));
            transaction.setTransactionStatus(TransactionStatus.SUCCESS);
            transaction.setUpdatedAt(LocalDateTime.now());
            transactionRepository.save(transaction);

            transactionAuditService.log(txnId, userId, request.getTransactionType().name(), ip, deviceId); // this is use for tracking purpose..
           // kafkaTemplate.send("transaction-event", transaction);
            return map(transaction);
        } catch (Exception ex) {
            transaction.setTransactionStatus(TransactionStatus.FAILED);
            transaction.setUpdatedAt(LocalDateTime.now());
            transactionRepository.save(transaction);
            throw new RuntimeException("Transaction failed: " + ex.getMessage());
        }
    }
    private TransactionResponse map(Transaction transaction) {
        return TransactionResponse.builder()
                .txnId(transaction.getTxnId())
                .transactionStatus(transaction.getTransactionStatus())
                .amount(transaction.getAmount())
                .build();

    }


    @CircuitBreaker(name = "accountService",fallbackMethod = "accountFallBack")
    public AccountDto getAccountWithProtection(String accountNumber){
        return accountClient.getAccount(accountNumber);
    }
    public AccountDto accountFallBack(String accountNumber,Exception ex){
        throw new RuntimeException("Account service unavailable, please try again later");

    }
    @CircuitBreaker(name = "accountService",fallbackMethod = "balanceUpdateFallBAck")
    public void updateBalanceWithProtection(BalanceUpdateRequest request){
        accountClient.updateBalance(request);
    }
    public void balanceUpdateFallBAck(BalanceUpdateRequest request,Exception ex){
        throw new RuntimeException("Account service unavailable, please try again later");
    }
}
