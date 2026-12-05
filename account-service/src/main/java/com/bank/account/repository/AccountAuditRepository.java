package com.bank.account.repository;

import com.bank.account.entity.AccountAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountAuditRepository extends JpaRepository<AccountAudit,Long> {

}
