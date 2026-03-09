package com.example.demo.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

public record CommentDTO(
        Long id,

        @NotBlank(message = "Content is required")
        String content,

        @NotNull(message = "Post ID is required")
        Long postId,

        Long authorId,
        String authorUsername,
        String postTitle,
        LocalDateTime commentedAt,
        LocalDateTime editedAt,
        String editedByUsername
){}