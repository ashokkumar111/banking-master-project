package com.bank.authservice.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.server.authorization.authentication.OAuth2AuthorizationGrantAuthenticationToken;

import java.util.Map;
import java.util.Set;

/**This is data holder class , esko through custom grant_type implement kiya hai,
 * yeha per custom otp grant_type bnaya h,
 * **/
public class OtpAuthenticationToken extends OAuth2AuthorizationGrantAuthenticationToken {
    private final String userName;
    private final String otp;
    private final String ip;
    private final String deviceId;
    public OtpAuthenticationToken(
                                  Authentication clientPrinciple,
                                  Set<String> scopes,
                                  Map<String,Object> additionalParameter){
        super(new AuthorizationGrantType("otp"),clientPrinciple,additionalParameter);

        this.userName=(String) additionalParameter.get("username");
        this.otp=(String) additionalParameter.get("otp");
        this.ip=(String) additionalParameter.get("ip");
        this.deviceId=(String) additionalParameter.get("deviceId");

    }


    public String getUserName() {
        return userName;
    }

    public String getOtp() {
        return otp;
    }

    public String getIp() {
        return ip;
    }

    public String getDeviceId() {
        return deviceId;
    }
}
