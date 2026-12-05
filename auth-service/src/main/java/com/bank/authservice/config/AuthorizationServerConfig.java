package com.bank.authservice.config;

import com.bank.authservice.domain.User;
import com.bank.authservice.repository.UserRepository;
import com.bank.authservice.security.OtpAuthenticationConverter;
import com.bank.authservice.security.OtpAuthenticationProvider;
import com.nimbusds.jose.jwk.source.JWKSource;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.authorization.OAuth2AuthorizationServerConfigurer;
import com.nimbusds.jose.proc.SecurityContext;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.OAuth2Token;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
import org.springframework.security.oauth2.server.authorization.token.*;
import org.springframework.security.web.SecurityFilterChain;
import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class AuthorizationServerConfig {
    private final UserRepository userRepository;

    /**
     * Security manage in two way one is using mono
     **/
    @Bean
    @Order(-1)
    SecurityFilterChain authServerSecurityFilterchain(HttpSecurity http,
                                                      OtpAuthenticationConverter otpConverter,
                                                      OtpAuthenticationProvider otpProvider) throws Exception {

        OAuth2AuthorizationServerConfigurer configurer = new OAuth2AuthorizationServerConfigurer(); /**ye ek esa sever component hota h jo Authorization server pr direct controll deta hai. eski help se hm bahut sari cheeje controll/Customize kr skte hai, jese token end point ka behaviour, means konsa converter use hoga konsa provider use hoga,authorization end pont ka flow kya hoga, eske alawa JWT token ke under kis tarha ka data jayega, eske through custom grant type bhi implement kr skte hai.**/
        //OAuth2AuthorizationServerConfiguration.applyDefaultSecurity(http);
        // http.csrf(csrf->csrf.disable()).formLogin(Customizer.withDefaults());
        /** formLogin:-if any user login nhi h or bo secure end point ko
         * access krne ka try kr rha hai, to security ek default login form
         * open kr degi, jaha pr user apne username & password se login krke
         * use kr skta h **/

        http.csrf(csrf1 -> csrf1.disable())
                .securityMatcher(configurer.getEndpointsMatcher())
                .with(configurer, authServer -> authServer.tokenEndpoint(tokenEndPont -> tokenEndPont
                        .accessTokenRequestConverter(otpConverter)
                        .authenticationProvider(otpProvider)));

        return http.build();
    }

    //<? extends OAuth2Token> , while cart kiya h, esme koi si bhi class aa skti h bus us class ne "OAuth2Token" ko extend kiya ho
    @Bean
    public OAuth2TokenGenerator<? extends OAuth2Token> tokenGenerator(JWKSource<SecurityContext> jwkSource,OAuth2TokenCustomizer<JwtEncodingContext> customizer) {
        JwtGenerator jwtGenerator = new JwtGenerator(new NimbusJwtEncoder(jwkSource));
        jwtGenerator.setJwtCustomizer(customizer);
        OAuth2AccessTokenGenerator accessTokenGenerator = new OAuth2AccessTokenGenerator();
        return new DelegatingOAuth2TokenGenerator(jwtGenerator, accessTokenGenerator);
    }

    //this bean create for add custom claim, using by OAuth2TokenCustomizer
    //ye bhi Context holder hai, jis tarah se hm SecurityContext Holder use kr rhe the
    @Bean
    public OAuth2TokenCustomizer<JwtEncodingContext> tokenCustomizer() {
        return context -> {
            if (OAuth2TokenType.ACCESS_TOKEN.equals(context.getTokenType())) {
                Authentication principal = context.getPrincipal(); //JwtEncodingContext se getPrincipal() and  Authentication se jo getPrincipal() call krte h dono me differance hota hai
                if (principal.getPrincipal() instanceof UserDetails user) { //yaha pr principal ko Userdetail me cast kiya hai
                    User dbUser = userRepository.findByUserName(user.getUsername()).orElseThrow(() -> new RuntimeException("User not found."));
                    context.getClaims().claim("userId", dbUser.getId()); //yaha pr claim me userId set kr rhe hai. other detail bhi set kr skte hai.
                    //context.getClaims().claim("userName", dbUser.getUserName()); // this is not required now
                    /**we are set authorities in claim of token**/
                    List<String> authorities = user.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
                    context.getClaims().claim("authorities",authorities);
                }
            }
        };
    }
}
