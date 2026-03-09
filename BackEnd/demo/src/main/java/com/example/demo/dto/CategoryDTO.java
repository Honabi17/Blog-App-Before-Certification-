package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryDTO(
        Long id,

        @NotBlank(message = "Category name is required")
        @Size(min= 2, max = 50, message = "Category name must be between 2 and 50 characters")
        String name,

        @Size(max = 365, message = "Description cannot exceed 365 characters")
        String description
){}
