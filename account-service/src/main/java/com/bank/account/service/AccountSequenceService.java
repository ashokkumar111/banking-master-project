package com.bank.account.service;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

//Video 43,time 13.52
@Service
@RequiredArgsConstructor
public class AccountSequenceService {
    private final JdbcTemplate jdbcTemplate;

    public long getNext() {
        return jdbcTemplate.queryForObject("SELECT nextval('account_seq')", Long.class);
    }

}
