package com.bank.authservice.security;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationConverter;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * This is data Converter class , esko through custom grant_type implement kiya hai,
 * yeha per custom otp grant_type bnaya h,
 * <p>
 * http://localhost:9000/oauth2/token
 **/
@Component
public class OtpAuthenticationConverter implements AuthenticationConverter {
    @Override
    public  Authentication convert(HttpServletRequest request) {
        String grantType = request.getParameter("grant_type");
        String ip = request.getRemoteAddr();
        String deviceId = request.getHeader("X-Device-Id");

        if (!"otp".equals(grantType)) {
            return null;
        }

        String username = request.getParameter("userName");
        String otp = request.getParameter("otp");
        // Get authenticated OAuth2 client
        Authentication clientPrincipal = SecurityContextHolder.getContext().getAuthentication();

        return new OtpAuthenticationToken(clientPrincipal, null,
                Map.of(
                        "username", username,
                        "otp", otp,
                        "ip", ip,
                        "deviceId", deviceId
                ));
    }
}
