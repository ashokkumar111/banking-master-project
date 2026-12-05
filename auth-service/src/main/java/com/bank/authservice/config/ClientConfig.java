package com.bank.authservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;

import java.time.Duration;
import java.util.UUID;

@Configuration
public class ClientConfig {

    /**
     * Jo OAuth2 Client hai usko Register kr date hai, OAuthorization Server me,
     * jo bhi services Token ko verify karegi usko yaha pr register krege
     * abhi client service Api-gateway  h, which will verify token, thatswhy register in OAuthorization Server.
     **/

    /**auth-service:-es service  2 authenticate ke flow banege ek hoga user authenticate ke liye and
     *  another for Machine to Machine authentication.
     *  yaha pr machone to machine authentication ki jarurat esliye pd rhi hai
     *  qki ApiGateway ke through jo bhi request ayengi usko edher AuthSever ke JWK ke
     *  through verify krenge ki jo request hai bo validate hai ya nhi hai,
     *  matlb yaha hum oAuth2 ka use kr rhe h es bajah se machine to machine authentication jarury hai.
     *
     *  user jab bhi postmen ya form ke through apna crediantial fill krke login karega to usko bhi auth-service
     *  me check krna padega ki user valid hai ya nhi hai, es bajah se dono authentication jarury hai.
     *  **/

    @Bean
    public RegisteredClientRepository registeredClientRepository(PasswordEncoder passwordEncoder) {
        RegisteredClient bankingClient =
                RegisteredClient.withId(UUID.randomUUID().toString())
                        .clientId("api-gateway")
                        .clientSecret(passwordEncoder.encode("secret123"))
                        //this method written by ashok..
                        .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)

                .authorizationGrantType(new AuthorizationGrantType("otp"))

                .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
                .authorizationGrantType(AuthorizationGrantType.CLIENT_CREDENTIALS)

                .scope("accounts.read").tokenSettings(TokenSettings.builder().accessTokenTimeToLive(java.time.Duration.ofMinutes(58)).refreshTokenTimeToLive(Duration.ofDays(7))
                        .reuseRefreshTokens(false).build()).build();
        return new InMemoryRegisteredClientRepository(bankingClient);
    }
}
