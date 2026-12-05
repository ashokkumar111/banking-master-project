package com.bank.costomer.repository;

import com.bank.costomer.entity.KycDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KycRepository extends JpaRepository<KycDetails,Long> {
    Optional<KycDetails> findByCustomerId(Long customerId);

}
