package com.bank.authservice.service;

import com.bank.authservice.domain.User;
import com.bank.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * UserDetailsService:- Spring security ke pass only username hai but user ki detail nhi hai,
 * to ye UserDetailsService is responsible to communicate with database and get user detail
 * User:--ye User ki detail store krti hai and spring security ko provide krti hai.
 **/
@Service
@RequiredArgsConstructor
public class CustomUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUserName(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));

/**user.getRoles().stream().map(role->new SimpleGrantedAuthority(role.getName())).collect(Collectors.toList()):-
 * #jb bhi hum roll dete hai ya roll set krte hai to jo spring security hai usko ye roll "authorities formate"
 * me chahiye hote hai, to pahale hum esko "authorities formate" me convert krte hai eske bad
 * spring security ko return krtte hai
 *
 * #.Authority kya hoti h? to ye GrantAuthority name ka interface hota h, usi me eko convert
 * krna pdta h, but GrantAuthority ek interface hai es bajah se uska object nhi bnaya ja  sakta,
 * to hum eske liye ek implementation late hai jise hum "SimpleGrantedAuthority" bolte h usi
 * ka hum yaha use kr rhe h
 *
 * **/
        return new org.springframework.security.core.userdetails.User(
               /* user.getUserName(),
                user.getPassword(),
                user.getRoles().stream()
                        .map(role->new SimpleGrantedAuthority(role.getName()))  //yaha only roll ko authority me convert krke, spring security ko return kr rhe hai.
                        .collect(Collectors.toList()));*/


                user.getUserName(),
                user.getPassword(),
                user.getRoles().stream()
                        .flatMap(role -> Stream.concat(
                                Stream.of(new SimpleGrantedAuthority(role.getName())),  /** yaha role ke saath permission ko bhi authority me convert krke, spring security ko return kr sakte h**/
                                role.getPermissions().stream().map(permission -> new SimpleGrantedAuthority(permission.getName()))))
                        .collect(Collectors.toList()));
    }
}
