package com.example.demo.controllers;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.UserDTO;
import com.example.demo.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){

        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> findById(@PathVariable Long id){

        UserDTO foundUser = userService.findById(id);
        return ResponseEntity.ok(foundUser);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<UserDTO> findByUsername(@PathVariable String username){

        UserDTO foundUsername = userService.findByUsername(username);
        return ResponseEntity.ok(foundUsername);
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> findAll(){
        return ResponseEntity.ok(userService.findAll());
    }

    @PatchMapping("/{id}/role")
    @PreAuthorize("hashRole('ADMIN')")
    public ResponseEntity<String> promote(@PathVariable Long id){
        userService.promoteToAdmin(id);
        return ResponseEntity.ok("User Promoted to ADMIN");
    }
}
