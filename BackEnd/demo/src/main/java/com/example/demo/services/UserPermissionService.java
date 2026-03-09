package com.example.demo.services;

import com.example.demo.dto.UserPermissionDTO;

public interface UserPermissionService {
    void updateUserPermissions(Long userId, UserPermissionDTO dto);
}
