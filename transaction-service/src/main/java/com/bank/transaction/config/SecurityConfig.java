package com.bank.transaction.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SecurityFilterChain:- security filter me hme kya btane ki need hoti hai:-
 * 1. csrf ko desable krna
 * 2. konsi api public rahegi or konsi api private and secure rahengi.
 * 3. Jo JWT hai bo konsa use kr rhe ho. Auth2 use kr rhe ho ya simple JWT use kr rhe ho.
 * **/


/**There are two way to handle 403 error response code
 *  1. jwtAuthenticationConverter bna kr oauth2 ke saath use krna to 403 ka issue hai bo fix ho jayega
 *  2. and dusra tarika hai, jaha pr token generate ke rhe hai waha pe, authority na bhej kr, scope send krna hai,
 *  scope send krne ki bajah se jo spring security hoti hai bo samajh jati hai schop ko kese use krna hai.
 * **/

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.csrf(csrf->csrf.disable())
            .authorizeHttpRequests(auth->auth
                    .requestMatchers("/actuator/**").permitAll()
                    .anyRequest().authenticated())
            //.oauth2ResourceServer(oath2->oath2.jwt(Customizer.withDefaults()));
            .oauth2ResourceServer(oauth2->oauth2.jwt(jwt->jwtAuthenticationConverter()));
    return http.build();

    /**
     * Spring Security:-
     * 1.Extracts the JWT token.
     * 2.Validates the token's signature.
     * 3.Validates claims such as expiration.
     * 4.Creates an authenticated security context if validation succeeds.
     * **/

}


    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
    JwtGrantedAuthoritiesConverter authoritiesConverter = new JwtGrantedAuthoritiesConverter();
       // Read custom authorities claim from JWT
        authoritiesConverter.setAuthoritiesClaimName("authorities");
        // Don't add SCOPE_ or ROLE_ prefix
        authoritiesConverter.setAuthorityPrefix("");

        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);

        return converter;
    }

}
