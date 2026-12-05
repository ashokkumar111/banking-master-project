package com.bank.account.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

/**
 * @EnableMethodSecurity:- eske through method level authorization enable ho jayega and
 * jb bhi koi method call ayega to ye request ko intercept krke authority check krega
 *
 * @PreAuthorize(),@PostAuthorize, @Authorize, enko enable krne kr liye, hme method Security
 *          ko enable krna padta hai, mtlb configuration me btana pdta hai ki hm method security ko
 *          enable kr rhe hai and apko(security) jaha bhi Service, Controller me @PreAuthorize, @PostAuthorize,
 *          @Authorize es type ke annotation milte hai, to unko apko(security ko) intercept krke jo
 *         bhi hmne uske under likha hai "hasRoll" ya "hasAuthority" usko check krna hai.
 */

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf(csrf->csrf.disable())
                .authorizeHttpRequests(auth->
                        auth.anyRequest().authenticated())
                //.oauth2ResourceServer(oauth2->oauth2.jwt(Customizer.withDefaults()));  //this verify jwt token
                .oauth2ResourceServer(oauth2->oauth2.jwt(jwt-> jwtAuthenticationConverter()));
        return httpSecurity.build();


    }

    /**this will read authority from jwt token**/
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
