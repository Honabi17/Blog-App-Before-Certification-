package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateCommentDTO(
        @NotBlank(message = "Content is required")
        String content
) {
}
