package com.bank.account.controller;

import com.bank.account.dto.AccountDto;
import com.bank.account.dto.AccountResponse;
import com.bank.account.dto.BalanceUpdateRequest;
import com.bank.account.dto.CreateAccountRequest;
import com.bank.account.service.AccountService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * Yaha pr @PreAuthorize ka use krke security  implement kr rahe hai. esme 2 type se
 * security lga skte hai:-
 * 1.First is:- "hasRoll" kr skte hai mtlb security ko bta
 * skte hai jiska role yaha pr mentioned hai. agar wahi role ka banda yaha ata hai or esko access
 * krta hai  to es method ko access kr payega. otherwise us request ke through es
 * method ko access nhi kiya ja skta
 *
 * 2.Second is set kr skte hai "hasAuthority" mtlb jisko bhi account create krne ki authority hai
 * only that person able to access of this method, other request es method ko access nhi kr payegi.
 *
 * @PreAuthorize(),@PostAuthorize, @Authorize, enko enable krne kr liye, hme method Security
 * ko enable krna padta hai, mtlb configuration me btana pdta hai ki hm method security ko
 * enable kr rhe hai and apko(security) jaha bhi Service, Controller me @PreAuthorize, @PostAuthorize,
 * @Authorize es type ke annotation milte hai, to unko apko(security ko) intercept krke jo
 * bhi hmne uske under likha hai "hasRoll" ya "hasAuthority" usko check krna hai
 * **/
@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;
   // @PreAuthorize("hasRole('ADMIN')")//role base authorization  hai ye, ADMIN= role ka name hai

    @PreAuthorize("hasAuthority('CREATE_ACCOUNT')") //permission base authorization hai ye, CREATE_ACCOUNT=authority/permission ka name
    @PostMapping
    public AccountResponse create(@RequestBody CreateAccountRequest request, HttpServletRequest httpRequest){
       String ip=httpRequest.getRemoteAddr();
       String deviceId=httpRequest.getHeader("X-Device-Id");
        return accountService.accountCreate(request,ip,deviceId);
    }

    @GetMapping("/internal")  //this call from transaction micro-service.
    public AccountDto getAccount(@RequestParam("accountNumber") String accountNumber){
        System.out.println("AccountController="+accountNumber);
        AccountResponse accountResponse= accountService.findByAccountNumber(accountNumber);
        AccountDto accountDto= AccountDto.builder()
                .accountNumber(accountResponse.getAccountNumber())
                .balance(accountResponse.getBalance())
                .status(accountResponse.getAccountStatus().name())
                .build();
         return accountDto;
    }

    @PostMapping("/internal/update-balance") //this call from transaction micro-service.
    public void updateBalanceFunc(@RequestBody BalanceUpdateRequest request){
        accountService.updateBalance(request);
    }

}
