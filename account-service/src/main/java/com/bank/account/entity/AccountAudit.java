package com.bank.account.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**esme bo field rakhenge jo customer ko track krne me help full hongi,
 * mtlb customer konsi activity perform kr rha hai account service me.**/
@Entity
@Table(name = "account_audit")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AccountAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accountNumber;
    private Long userId;
    private String action;
    private String ip;
    private String deviceId;
    private LocalDateTime createdAt;
}
