package com.example.demo.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserDTO(
        Long id,

        @NotBlank(message = "Username is required")
        String username,

        String role,

        @Valid
        PersonDTO person
){}
