package com.bank.authservice.security;

import com.bank.authservice.service.CustomUserDetailService;
import com.bank.authservice.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2Token;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
import org.springframework.security.oauth2.server.authorization.authentication.OAuth2AccessTokenAuthenticationToken;
import org.springframework.security.oauth2.server.authorization.authentication.OAuth2ClientAuthenticationToken;
import org.springframework.security.oauth2.server.authorization.context.AuthorizationServerContextHolder;
import org.springframework.security.oauth2.server.authorization.token.DefaultOAuth2TokenContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenGenerator;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OtpAuthenticationProvider implements AuthenticationProvider {
    private final OtpService otpService;
    private final CustomUserDetailService userDetailService;
    /**esko loosly couple banane ke liye Wile card ka use kr rhe h,**/
    private final OAuth2TokenGenerator<? extends OAuth2Token> tokenGenerator;

    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
     OtpAuthenticationToken otpAuthenticationToken= (OtpAuthenticationToken) authentication;
       String userName= otpAuthenticationToken.getUserName();
       String otp= otpAuthenticationToken.getOtp();
       String ip = otpAuthenticationToken.getIp();
       String deviceId= otpAuthenticationToken.getDeviceId();

       if (!otpService.verifyOtp(userName,otp,ip,deviceId)){
           throw new BadCredentialsException("Invalid otp..");
       }

        UserDetails userDetails=userDetailService.loadUserByUsername(userName);
       // return new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities()); //this is use for simple JWT generation

        DefaultOAuth2TokenContext tokenContext=DefaultOAuth2TokenContext.builder()
                .registeredClient(((OAuth2ClientAuthenticationToken) otpAuthenticationToken.getPrincipal()).getRegisteredClient())
                .principal(new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities()))
                .authorizationServerContext(AuthorizationServerContextHolder.getContext())
                .tokenType(OAuth2TokenType.ACCESS_TOKEN)
                .authorizationGrantType(new AuthorizationGrantType("otp"))
                .authorizationGrant(otpAuthenticationToken)
                .build();

       OAuth2Token oAuth2Token= this.tokenGenerator.generate(tokenContext);
       /**OAuth2Token token we convert/wrap kr rhe h  Access token me**/
        OAuth2AccessToken accessToken=new OAuth2AccessToken(
                OAuth2AccessToken.TokenType.BEARER,
                oAuth2Token.getTokenValue(),
                oAuth2Token.getIssuedAt(),
                oAuth2Token.getExpiresAt(),
                tokenContext.getAuthorizedScopes());

        /**Esme 3 cheje(register client,principal,access token) pass krna pdta hai**/
        return new  OAuth2AccessTokenAuthenticationToken(
                ((OAuth2ClientAuthenticationToken) otpAuthenticationToken.getPrincipal()).getRegisteredClient(), //register client
                (Authentication) otpAuthenticationToken.getPrincipal(), //principal mtlb authorize kon h
                accessToken);  //access token

    }

    @Override
    public boolean supports(Class<?> authentication) {
       // OtpAuthenticationToken.class.isAssignableFrom(authentication);
        return OtpAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
