package com.example.demo.controllers;

import com.example.demo.dto.UserPermissionDTO;
import com.example.demo.services.UserPermissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserPermissionController {

    private final UserPermissionService permissionService;

    public UserPermissionController(UserPermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @PutMapping("/{userId}/permissions")
    public ResponseEntity<?> updatePermissions(
            @PathVariable Long userId,
            @RequestBody UserPermissionDTO dto)
    {
        permissionService.updateUserPermissions(userId, dto);

        return ResponseEntity.ok("Permissions updated successfully");
    }
}
