package com.bank.authservice.controller;

import com.bank.authservice.domain.User;
import com.bank.authservice.repository.UserRepository;
import com.bank.authservice.service.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * Video 12
 **/
@RestController
@RequestMapping("/auth")  //which is use for "parent end pont"
@RequiredArgsConstructor
public class LoginController {
    private final AuditService auditService;

    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final OtpService otpService;
    private final SmsService smsService;
    private final EmailService emailService;

    @PostMapping("/login-success")
    public void loginSuccess(@RequestParam String userName, HttpServletRequest request   /**this is get ip address**/) {
        auditService.logSuccess(userName, request.getRemoteAddr());
    }

    @PostMapping("/login-failure")
    public void loginFailure(@RequestParam String name, @RequestParam String reason, HttpServletRequest request/**this is get ip address of user**/) {
        auditService.logFailure(name, request.getRemoteAddr(), reason);
    }

    /**
     * Video 21
     **/
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam("userName") String userName, @RequestParam("password") String password, HttpServletRequest httpServletRequest /**user ki system IP and device ki ID ko nikal skte h, IP and ID getting security purpose, we can prevent "Brootal F Attack"**/) {
        User user = userService.findByUserName(userName);
        if (!user.isAccountNonLocked()&& user.getLockedTime() != null) {
          /* if (user.getLockedTime() == null) {
               throw new RuntimeException("Account locked. Contact administrator.");
           }*/

            if (user.getLockedTime().plusMinutes(15).isBefore(LocalDateTime.now())) {
                user.setAccountNonLocked(true);
                user.setFailedAttempts(0);
                userRepository.save(user);
            } else {
                throw new RuntimeException("Account Locked. Try After 15 Minutes");
            }
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            user.setFailedAttempts(user.getFailedAttempts() + 1);
            if (user.getFailedAttempts() >= 5) {
                user.setAccountNonLocked(false);
                user.setLockedTime(LocalDateTime.now());
            }
            userRepository.save(user);
            throw new RuntimeException("Invalid Credential");
        }

        user.setFailedAttempts(0);
        userRepository.save(user);

        String ip = httpServletRequest.getRemoteAddr();
        String deviceId = httpServletRequest.getHeader("X-Device-Id");
        String otp = otpService.generateOtp(userName, ip, deviceId);
        System.out.println("Otp========" + otp);
        //smsService.sendOtp(user.getPhoneNumber(),otp);
        //emailService.sendOtp(user.getEmail(),otp);
        return ResponseEntity.ok("Otp sent");
    }
}
