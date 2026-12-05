package com.bank.authservice.event;

import com.bank.authservice.domain.User;
import com.bank.authservice.repository.UserRepository;
import com.bank.authservice.service.EmailService;
import com.bank.authservice.service.OtpService;
import com.bank.authservice.service.SmsService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OtpLoginSuccessHandler implements AuthenticationSuccessHandler {
    private final SmsService smsService;
    private final OtpService otpService;
    private final EmailService emailService;
    private final UserRepository userRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        String userName = authentication.getName();
        String ip = request.getRemoteAddr();
        String deviceId = request.getHeader("X-Device-Id");
        User user = userRepository.findByUserName(userName).orElseThrow(() -> new RuntimeException("User not found"));
        String otp = otpService.generateOtp(userName, ip, deviceId);
        if (user.getPhoneNumber() != null) {
            smsService.sendOtp(user.getPhoneNumber(), otp);
        }
        if (user.getEmail() != null) {
            emailService.sendOtp(user.getEmail(), otp);
        }
    }
}
