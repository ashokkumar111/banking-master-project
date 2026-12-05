package com.bank.transaction.entity;

import com.bank.transaction.enumrator.TransactionStatus;
import com.bank.transaction.enumrator.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * jb hm "id" le rhe hai to "txnId" q le rhe h?
 * Ans: Dono id ka use alag-alag hai,
 * 1.id:-Jo id hai bo database maintain/save krne ke liye use ho rhi hai. mtlb database
 * me jb data save/set hoga to usme bo id ki jarurat padegi, kisi bhi database ko
 * unickly identify krne ke liye.
 *
 * 2.txnId:-but jo transaction id  hai uska kaam hai, internal and external transaction
 * ko maintain krne ke liye, mtlb transaction management ke liye jo cheeje use hogi
 * uske liye  transaction_id ka use hoga. na ki es database id ka.
 *
 *3.referenceId:-jiska use refund me, ya transaction field me ya other cheejo use kiya jayega
 * **/
@Entity
@Table(name = "transactions")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "txn_id", unique = true, nullable = false)
    private String txnId;

    @Column(name = "account_number", nullable = false)
    private String accountNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type")
    private TransactionType transactionType;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_status")
    private TransactionStatus transactionStatus;

    @Column(name = "amount", precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "reference_id",unique = true)
    private String referenceId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

   /* @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String txnId;
    private String accountNumber;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    @Enumerated(EnumType.STRING)
    private TransactionStatus transactionStatus;
    private BigDecimal amount;
    private String referenceId;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;*/
}
