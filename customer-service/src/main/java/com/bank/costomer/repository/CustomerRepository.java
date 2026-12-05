package com.bank.costomer.repository;

import com.bank.costomer.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

    Optional<Customer> findByUserIdAndIsDeletedFalse(Long userId);//such type user data getting, which is not deleted.
}
