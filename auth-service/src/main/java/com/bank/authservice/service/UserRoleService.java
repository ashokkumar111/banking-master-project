package com.bank.authservice.service;

import com.bank.authservice.domain.Role;
import com.bank.authservice.domain.User;
import com.bank.authservice.repository.RoleRepository;
import com.bank.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**role assign krne ke liye and role remove krne ke liye..because assume that yadi
 *  bo user us bank me nhi rahata hai to bank ko us user ka ROLE hai bo remove krna pdega**/
@Service
@RequiredArgsConstructor
public class UserRoleService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    public void assignRoleToUser(Long userId, Long roleId){
      User user= userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
      Role role=roleRepository.findById(roleId).orElseThrow(()->new RuntimeException("Role not found"));

        user.getRoles().add(role);
        userRepository.save(user);

    }

    public void removeRoleFromUser(Long userId,Long roleId){
        User user= userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
        user.getRoles().removeIf(role -> role.getId().equals(roleId));
        userRepository.save(user);
    }

}
