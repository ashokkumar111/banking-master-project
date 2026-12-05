package com.bank.authservice.controller;

import com.bank.authservice.service.UserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/user-role")
@RequiredArgsConstructor
public class UserRoleAdminController {
    private final UserRoleService userRoleService;

    @PostMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<?> assignRole(@PathVariable("userId") Long userId, @PathVariable("roleId") Long roleId) {
        userRoleService.assignRoleToUser(userId, roleId);
        return ResponseEntity.ok("Role assigned successfully");
    }

    @DeleteMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<?> removeRole(@PathVariable Long userId, @PathVariable Long roleId) {
        userRoleService.removeRoleFromUser(userId, roleId);
        return ResponseEntity.ok("Role remove successfully");
    }
}
