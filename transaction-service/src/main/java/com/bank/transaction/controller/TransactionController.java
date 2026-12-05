package com.bank.transaction.controller;

import com.bank.transaction.dto.TransactionRequest;
import com.bank.transaction.dto.TransactionResponse;
import com.bank.transaction.entity.Transaction;
import com.bank.transaction.enumrator.TransactionStatus;
import com.bank.transaction.enumrator.TransactionType;
import com.bank.transaction.repository.TransactionRepository;
import com.bank.transaction.service.TransactionService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * yaha method level security add kr rhe hai,
 *
 * @PreAuthorize():- esme hmko batana pdta hai, security kis level pr lagani hai,
 * Role ke basis pr work kregi ya authority/permission ke basis pr.
 * Example:In @PreAuthorize(), we can use hasAuthority('TRANSFER_MONEY'), hasRole('ADMIN') according our requirement.
 */
@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;
    private final TransactionRepository transactionRepository;

    @PreAuthorize("hasAuthority('TRANSFER_MONEY')")
    @PostMapping
    public TransactionResponse transact(@RequestBody TransactionRequest request, HttpServletRequest httpRequest) {
        return transactionService.process(request, httpRequest.getRemoteAddr(), httpRequest.getHeader("X-Device-Id"));
    }


    //use of this- 1.jb apne koi transaction kiya or bo successfull ho gya tumhari side se, but bank side se kuch issue ki karaan success nhi hua to bank kuchh time baad reverse amount kr deti hai.
    // 2. kisi user ko money transfer kiya to sender side successful transfer ho gya but receiver side amount received nhi hua, to bank reverse amount process krti hai.
    //3. kisi wrong person ko money transfer ho gya us condition me bhi bank reverse amount process krti hai.

    @PostMapping("/reverse/{txnId}")
    public ResponseEntity<?> reverse(@PathVariable String txnId) {
        Transaction transaction = transactionRepository.findByTxnId(txnId).orElseThrow(() -> new RuntimeException("Transaction not found"));
        if (transaction.getTransactionStatus() != TransactionStatus.SUCCESS) {
         throw new RuntimeException("Only successful can be reverse");
        }
        TransactionRequest reversRequest=new TransactionRequest();
        reversRequest.setAccountNumber(transaction.getAccountNumber());
        reversRequest.setAmount(transaction.getAmount());
        reversRequest.setTransactionType(transaction.getTransactionType()== TransactionType.DEBIT ? TransactionType.CREDIT : TransactionType.DEBIT);
        return ResponseEntity.ok(transactionService.process(reversRequest,"System","reversal"));
    }
}
