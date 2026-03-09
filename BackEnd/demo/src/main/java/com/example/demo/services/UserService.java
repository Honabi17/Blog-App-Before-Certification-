package com.example.demo.services;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.UserDTO;

import java.util.List;

public interface UserService {

    UserDTO register(RegisterRequest request);

    UserDTO findById(Long id);
    UserDTO findByUsername(String username);
    List<UserDTO> findAll();

    void promoteToAdmin(Long id);
}
