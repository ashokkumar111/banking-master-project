package com.bank.transaction.repository;

import com.bank.transaction.entity.TransactionAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionAuditRepository extends JpaRepository<TransactionAudit,Long> {
}
