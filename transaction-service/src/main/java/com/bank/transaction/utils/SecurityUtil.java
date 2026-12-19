package com.bank.transaction.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

public class SecurityUtil {
    public static Long getUserId(){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        if (authentication==null){
            throw new RuntimeException("Authentication not contain user detail");
        }
        Jwt jwt= (Jwt) authentication.getPrincipal();
        return jwt.getClaim("userId");
    }
}
