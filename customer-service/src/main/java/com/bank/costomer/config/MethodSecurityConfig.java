package com.bank.costomer.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

//Video-31
@Configuration
@EnableMethodSecurity //preAuthorize,postAuthorize, secure, all these process start
public class MethodSecurityConfig {

}
