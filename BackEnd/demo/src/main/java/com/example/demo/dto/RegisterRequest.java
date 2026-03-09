package com.example.demo.dto;

import com.example.demo.entity.enums.Role;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "Username is required")
        String username,

        @NotBlank(message = "Password is required")
        @Size(min = 4, message = "Password must have at least 4 characters")
        String password,

        @NotNull(message = "Person information is required")
        @Valid
        PersonDTO person,

        Role role
){}