package com.bank.account.service;

import com.bank.account.client.CustomerClient;
import com.bank.account.dto.AccountResponse;
import com.bank.account.dto.BalanceUpdateRequest;
import com.bank.account.dto.CreateAccountRequest;
import com.bank.account.dto.CustomerDto;
import com.bank.account.entity.Account;
import com.bank.account.enumrate.AccountStatus;
import com.bank.account.repository.AccountRepository;
import com.bank.account.security.SecurityUtils;
import com.bank.account.utills.AccountNumberGenerator;
import com.bank.account.validator.AccountValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {
    private final AccountRepository accountRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final CustomerClient feignClient;
    private final AccountSequenceService accountSequenceService;
    private final AccountNumberGenerator accountNumberGenerator;
    private final DistributedLockService distributedLockService;

    public AccountResponse accountCreate(CreateAccountRequest accountRequest, String ip, String deviceId) {
        Long userId = SecurityUtils.userId();
        CustomerDto customer = feignClient.getCustomerByUserId(userId);
        Long customerId = customer.getId();

        //String accountNumber = "ACC" + System.currentTimeMillis();
        long seq = accountSequenceService.getNext();
        String accountNumber = accountNumberGenerator.generator("4201", "10", seq);
        AccountValidator.validateInitialDeposit(accountRequest.getInitialDeposit());
        AccountValidator.validateCustomer(customer);
        log.info(
                "Create account customerId={} accountType={} ",
                customerId,
                accountRequest.getAccountType());

        Account account = Account.builder()
                .accountNumber(accountNumber)
                .customer_id(customerId)
                .accountType(accountRequest.getAccountType())
                .balance(accountRequest.getInitialDeposit())
                .accountStatus(AccountStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Account saved = accountRepository.save(account);
        // kafkaTemplate.send("account-created", saved);
        return map(saved);
    }

    private AccountResponse map(Account account) {
        return AccountResponse.builder()
                .accountNumber(account.getAccountNumber())
                .accountType(account.getAccountType())
                .balance(account.getBalance())
                .accountStatus(account.getAccountStatus()).build();
    }

    public void updateBalance(BalanceUpdateRequest request) {
        log.info("Balance update started account={} transactionType={} amount={}",
                request.getAccountNumber(),
                request.getTransactionType(),
                request.getNewBalance());
        Account account = accountRepository.findByAccountNumber(request.getAccountNumber()).orElseThrow(() -> new RuntimeException("account number not found"));
        account.setBalance(request.getNewBalance());
        accountRepository.save(account);


        /* Account account = accountRepository.findByAccountNumberForUpdate(request.getAccountNumber()).orElseThrow(() -> new RuntimeException("account number not found"));
        if (account.getAccountStatus()==AccountStatus.BLOCKED) {
            throw new RuntimeException("Account Blocked");
        }

        BigDecimal currentBalance=account.getBalance();
        BigDecimal updatedBalance;
        if ("DEBIT".equals(request.getTransactionType())){
            if (currentBalance.compareTo(request.getNewBalance())<0){
                throw new RuntimeException("insufficient balance");
            }
            updatedBalance=currentBalance.subtract(request.getNewBalance());
        }else {
            updatedBalance=currentBalance.add(request.getNewBalance());
        }
        account.setBalance(updatedBalance);
        accountRepository.save(account);*/





        /**From here implement distributed locking**/
        /*distributedLockService.executeWithLock("account-lock" + request.getAccountNumber(), () -> {
            Account account = accountRepository.findByAccountNumberForUpdate(request.getAccountNumber()).orElseThrow(() -> new RuntimeException("account number not found"));
            if (account.getAccountStatus() == AccountStatus.BLOCKED) {
                throw new RuntimeException("Account Blocked");
            }

            BigDecimal currentBalance = account.getBalance();
            BigDecimal updatedBalance;
            if ("DEBIT".equals(request.getTransactionType())) {
                if (currentBalance.compareTo(request.getNewBalance()) < 0) {
                    throw new RuntimeException("insufficient balance");
                }
                updatedBalance = currentBalance.subtract(request.getNewBalance());
            } else {
                updatedBalance = currentBalance.add(request.getNewBalance());
            }
            account.setBalance(updatedBalance);
            accountRepository.save(account);
            return null;
        });*/
    }

    public AccountResponse findByAccountNumber(String accountNumber) {
        System.out.println("Account  number received:111============ " + accountNumber);
        Account account = accountRepository.findByAccountNumber(accountNumber).orElseThrow(() -> new RuntimeException("account number not found"));
        System.out.println("Account  number received:222============ " + account.getAccountNumber());
        return map(account);
    }


}
