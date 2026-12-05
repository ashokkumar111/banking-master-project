package com.bank.authservice.repository;

import com.bank.authservice.audit.LoginAuditEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginAuditRepository extends JpaRepository<LoginAuditEntity,Long> {
}
