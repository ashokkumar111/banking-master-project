package com.bank.account.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

public class SecurityUtils {

    public static Long userId(){
        /**here we get out JWT token from SecurityContextHolder**/
        /*Jwt jwt= ((JwtAuthenticationToken) SecurityContextHolder.getContext().getAuthentication()).getToken();
        return jwt.getClaim("userId");*/

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || !(auth instanceof JwtAuthenticationToken)) {
                throw new RuntimeException("Invalid Authentication for Jwt not found");
            }
            //here we are casting Authentication to JwtAuthenticationToken class because inside JwtAuthenticationToken class have getToken() method which will use to get token.
            JwtAuthenticationToken jwtAuth = (JwtAuthenticationToken) auth;
            Jwt jwt=jwtAuth.getToken();
            return jwt.getClaim("userId");

    }
}
