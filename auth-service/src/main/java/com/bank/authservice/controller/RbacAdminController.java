package com.bank.authservice.controller;

import com.bank.authservice.service.RolePermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/rbac")
@RequiredArgsConstructor
public class RbacAdminController {
    private final RolePermissionService rolePermissionService;

    @PostMapping("/role/{roleId}/permission/{permissionId}")
    public ResponseEntity<?> assignPermission(@PathVariable("roleId") Long roleId,@PathVariable("permissionId") Long permissionId){
       // System.out.println("assignPermission================"+roleId);
        rolePermissionService.assignPermissionToRole(roleId,permissionId);
        return ResponseEntity.ok("Permission assign successfully");
    }

    @DeleteMapping("/role/{roleId}/permission/{permissionId}")
    public ResponseEntity<?> removePermission(@PathVariable Long roleId,@PathVariable Long permissionId){
        rolePermissionService.removePermissionFromRole(roleId,permissionId);
        return ResponseEntity.ok("Permission remove successfully");
    }
}
