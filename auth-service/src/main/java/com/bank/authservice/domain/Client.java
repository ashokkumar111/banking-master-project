package com.bank.authservice.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "auth_clients")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String clientId;
    private String clientSecrete;
    private String scope;
    private boolean active;

}
