package com.bank.transaction.config;

import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

/**
 * eska use hota h feign client se jo request send kr rhe h, usko beech me ruk kr
 * modify krna, jese us request me token ko add krna. or eske pass authority hoti h
 * ki request ko modify kr sake. mtlb hme request me kuch or add krna hai ya remove
 * krna hai to hum eske through kr skte hai.
 **/

@Configuration
public class FeignSecurityConfig {
 /*   @Bean
    public RequestInterceptor requestInterceptor() {
        return requestTemplate -> {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.getCredentials() != null) {
                String token = auth.getCredentials().toString();
                requestTemplate.header("Authorization", "Bearer " + token);
            }
        };
    }*/

    @Bean
    public RequestInterceptor requestInterceptor() {

        return requestTemplate -> {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();

             if (auth instanceof JwtAuthenticationToken jwtAuth) {
                String token = jwtAuth.getToken().getTokenValue();
                requestTemplate.header("Authorization", "Bearer " + token);
                System.out.println("Feign: Authorization header forwarded successfully");
            } else {
                System.out.println("Feign: JWT authentication not found. Authentication = " + (auth == null ? "null" : auth.getClass().getName()));
            }



           /* if (auth == null) {
                throw new RuntimeException("Authentication not contain user detail");
            }
            Jwt jwt = (Jwt) auth.getPrincipal();
            String token= jwt.getTokenValue();
            requestTemplate.header("Authorization", "Bearer " + token);
            System.out.println("Feign: Authorization header forwarded successfully "+token);
*/
        };
    }
}
