package com.bank.authservice.service;

import com.bank.authservice.domain.User;
import com.bank.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
   private final UserRepository userRepository;

   public User authenticate(String userName){
       return userRepository.findByUserName(userName).filter(user -> user.isEnable()).orElseThrow(()-> new BadCredentialsException("Invalid user or disabled user"));

   }
}
