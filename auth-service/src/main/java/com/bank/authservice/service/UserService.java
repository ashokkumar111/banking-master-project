package com.bank.authservice.service;

import com.bank.authservice.domain.Permission;
import com.bank.authservice.domain.Role;
import com.bank.authservice.domain.User;
import com.bank.authservice.dto.RegisterRequest;
import com.bank.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User registerFunc(RegisterRequest request) {
        Set<Permission> permissionList=new HashSet<>();
        permissionList.add(new Permission(1L,"CREATE_ACCOUNT"));
        permissionList.add(new Permission(2L,"VIEW_ACCOUNT"));
        permissionList.add(new Permission(3L,"TRANSFER_MONEY"));
        permissionList.add(new Permission(4L,"APPROVE_TRNASACTION"));

        Set<Role> rolesList=new HashSet<>();
        rolesList.add(new Role(1L,"ROLE_ADMIN",permissionList));
        rolesList.add(new Role(2L,"ROLE_USER",permissionList));
//---------------------------------------------------------------------------------

        User user = User.builder()
                .userName(request.getUserName())
                .password(passwordEncoder.encode(request.getPassword()))
                .branchId(request.getBranchId())
                .employeeCode(request.getEmployeeCode())
                .enable(true)
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                //.roles(rolesList) //it use just for testing letter will bw remove
                .build();
        return userRepository.save(user);
    }

    public User findByUserName(String name) {
        User user = userRepository.findByUserName(name).orElseThrow(() -> new RuntimeException("User not found "+name));
        return user;
    }
}
