package com.bank.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {
    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        return http
                .csrf(csrf -> csrf.disable()) // Disable CSRF for stateless REST APIs

                // Authorization rules
                .authorizeExchange(auth -> auth
                        .pathMatchers("/public/**").permitAll()
                        .pathMatchers("/api/kyc/callback").permitAll()
                        .pathMatchers("/api/kyc/digilocker/status").permitAll()
                        .pathMatchers("/actuator/**").permitAll()
                        .pathMatchers("/api/admin/**").hasRole("ADMIN")
                        .pathMatchers("/api/customers/**").permitAll() //need remove latter
                        .anyExchange().authenticated()
                )

                // JWT authentication
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults())) //this line is used for JWT validation and authentication.
                .build();


        /** oauth2 Resource Server Work:-
         1.JWT validation,
         2.Signature validation,
         3.Expiration (exp) validation
         4.Issuer validation (if configured)
         5.Other configured JWT validators
         **/
    }


/**jwtDecoder()  this method added by me**/
    @Bean
    public ReactiveJwtDecoder jwtDecoder() {

        NimbusReactiveJwtDecoder decoder =
                NimbusReactiveJwtDecoder
                        .withJwkSetUri("http://localhost:9000/oauth2/jwks")
                        .build();


        decoder.setJwtValidator(
                JwtValidators.createDefaultWithIssuer(
                        "http://localhost:9000"
                )
        );

        return decoder;
    }
}
