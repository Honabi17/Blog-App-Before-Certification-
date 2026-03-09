package com.example.demo.services.impl;

import com.example.demo.dto.UserPermissionDTO;
import com.example.demo.entity.Category;
import com.example.demo.entity.User;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.exceptions.UnauthorizedException;
import com.example.demo.repositories.CategoryRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.UserPermissionService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@Transactional
public class UserPermissionServiceImpl implements UserPermissionService {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public UserPermissionServiceImpl(UserRepository userRepository, CategoryRepository categoryRepository) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    private User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated() || auth.getPrincipal().equals("anonymousUser")) {
            throw new UnauthorizedException("User not authenticated");
        }

        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new UnauthorizedException("User not authenticated"));
    }

    @Override
    public void updateUserPermissions(Long userId, UserPermissionDTO dto) {

        User requester = getAuthenticatedUser();


        if (!requester.getRole().name().equals("ADMIN")) {
            throw new AccessDeniedException("Only admins can update user permissions");
        }

        User target = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Set<Category> categories = new HashSet<>(categoryRepository.findAllById(dto.categoryIds()));

        if (categories.isEmpty() && !dto.categoryIds().isEmpty()) {
            throw new ResourceNotFoundException("Some categories were not found");
        }

        target.setAllowedCategories(categories);

        userRepository.save(target);
    }
}
