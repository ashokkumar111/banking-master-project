package com.bank.authservice.audit;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "login_audit")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginAuditEntity {
    /**
     * audit is use for which user is login, and at what time login, what is IP address , this kind of information contain by audit module.
     **/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private boolean success;
    private String ipAddress;
    private String reason;
    private LocalDateTime loginTime;

}
