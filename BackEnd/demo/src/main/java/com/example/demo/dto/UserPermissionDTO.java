package com.example.demo.dto;

import java.util.Set;

public record UserPermissionDTO(Set<Long> categoryIds) {
}
