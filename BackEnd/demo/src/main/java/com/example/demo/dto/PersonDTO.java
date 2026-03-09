package com.example.demo.dto;

public record PersonDTO(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String birthDay
){}
