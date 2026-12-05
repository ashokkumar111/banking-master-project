package com.bank.transaction.client;
import com.bank.transaction.dto.AccountDto;
import com.bank.transaction.dto.BalanceUpdateRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "ACCOUNT-SERVICE")
public interface AccountClient {
    @GetMapping("/accounts/internal")
    AccountDto getAccount(@RequestParam("accountNumber") String accountNumber);

    @PostMapping("/accounts/internal/update-balance")
    void updateBalance(@RequestBody BalanceUpdateRequest request);

}
