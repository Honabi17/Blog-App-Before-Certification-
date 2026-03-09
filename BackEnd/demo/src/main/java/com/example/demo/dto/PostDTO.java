package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

public record PostDTO(
        Long id,

        @NotBlank(message = "Title is required")
        @Size(min = 3, max = 150, message = "Title must be between 3 and 150 characters")
        String title,

        @NotBlank(message = "Content is required")
        String content,

        @NotEmpty(message = "At least one category must be provided")
        List<Long> categoryIds,

        Long authorId,
        String authorUsername
){}
