package com.bank.costomer.entity;

import com.bank.costomer.enums.KycStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "kyc_details")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class KycDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String panNumber;
    private String aadharNumber;

    @Enumerated(EnumType.STRING)
    private KycStatus kycStatus;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

}
