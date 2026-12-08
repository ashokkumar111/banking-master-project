package com.bank.transaction.resilience;

import com.bank.transaction.client.AccountClient;
import com.bank.transaction.dto.AccountDto;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

/**
 * Annotation ordering:- if we are using Resilience4j annotations. these all must be in given order.
 * 1.@Retry
 * 2.@CircuitBreaker
 * 3.@Bulkhead
 * 4.@TimeLimiter
 **/

@Service
@RequiredArgsConstructor
public class AccountProtectionService {

    private final AccountClient accountClient;

/*@Retry(name = "accountService",fallbackMethod = "accountFallBack")
@Bulkhead(name = "accountService",type = Bulkhead.Type.SEMAPHORE,fallbackMethod = "accountFallBack")

@CircuitBreaker(name = "accountService",fallbackMethod = "accountFallBack")
@TimeLimiter(name = "accountService")
public CompletableFuture<AccountDto>  getAccountWithProtection(String accountNumber){
    return CompletableFuture.supplyAsync(()-> accountClient.getAccount(accountNumber));
}
    public CompletableFuture<AccountDto> accountFallBack(String accountNumber,Exception ex){
        throw new RuntimeException("Account service unavailable, please try again later");

    }*/


    @Retry(name = "accountService", fallbackMethod = "accountFallBack")
    @CircuitBreaker(name = "accountService", fallbackMethod = "accountFallBack")
    @Bulkhead(name = "accountService", type = Bulkhead.Type.SEMAPHORE, fallbackMethod = "accountFallBack")
    @TimeLimiter(name = "accountService", fallbackMethod = "accountFallBack")
    public CompletableFuture<AccountDto> getAccountWithProtection(String accountNumber) {
        System.out.println("getAccountWithProtection -" + accountNumber);
        return CompletableFuture.supplyAsync(() -> accountClient.getAccount(accountNumber));
    }

    public CompletableFuture<AccountDto> accountFallBack(String accountNumber, Throwable ex) {
        return CompletableFuture.failedFuture(new RuntimeException("Account service unavailable, please try again later==", ex));
    }
}
