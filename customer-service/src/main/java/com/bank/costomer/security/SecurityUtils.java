package com.bank.costomer.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

public class SecurityUtils {

    public static Jwt getJwt() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth instanceof JwtAuthenticationToken)) {
            throw new RuntimeException("Invalid Authentication for Jwt not found");
        }
        //here we are casting Authentication to JwtAuthenticationToken class because inside JwtAuthenticationToken class have getToken() method which will use to get token.
        JwtAuthenticationToken jwtAuth = (JwtAuthenticationToken) auth;
        return jwtAuth.getToken();
    }

    public static Long getUserId() {
        Jwt jwt = getJwt();
        Object userId = jwt.getClaim("userId");
        if (userId == null) {
            throw new RuntimeException("User id claims not found");
        }
        return Long.valueOf(userId.toString());
    }

    public static String getUserName() {
        Jwt jwt = getJwt();
        String userName = jwt.getSubject();
        return userName;
    }
}
