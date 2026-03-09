package com.example.demo.services.impl;

import com.example.demo.dto.CategoryDTO;
import com.example.demo.entity.Category;
import com.example.demo.entity.User;
import com.example.demo.exceptions.BadRequestException;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.exceptions.UnauthorizedException;
import com.example.demo.mapper.CategoryMapper;
import com.example.demo.repositories.CategoryRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.CategoryService;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public CategoryServiceImpl(
            CategoryRepository categoryRepository,
            UserRepository userRepository
    ){
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    private User getAuthenticatedUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new UnauthorizedException("User not authenticated"));
    }

    @Override
    public CategoryDTO created(CategoryDTO dto) {

        if(categoryRepository.existsByName(dto.name())){
            throw new BadRequestException("Category already exists");
        }

        User owner = getAuthenticatedUser();

        Category category = CategoryMapper.toEntity(dto);
        category.setOwner(owner);

        Category saved = categoryRepository.save(category);

        return CategoryMapper.toDTO(saved);
    }

    @Override
    public void givePermission(Long id, String email) {

        User requester = getAuthenticatedUser();

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        boolean isOwner = category.getOwner().getId().equals(requester.getId());
        boolean isAdmin = requester.getRole().name().equals("ADMIN");

        if(!isOwner && !isAdmin){
            throw new AccessDeniedException("Only the owner can give permissions");
        }

        User user = userRepository.findByPersonEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        category.getAllowedUsers().add(user);
        categoryRepository.save(category);
    }

    @Override
    public List<CategoryDTO> findMyCategories() {

        User requester = getAuthenticatedUser();

        return categoryRepository.findByOwnerId(requester.getId())
                .stream()
                .map(CategoryMapper::toDTO)
                .toList();
    }

    @Override
    public CategoryDTO findById(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id:" + id));

        return CategoryMapper.toDTO(category);
    }

    @Override
    public List<CategoryDTO> findAll() {

        return categoryRepository.findAll()
                .stream()
                .map(CategoryMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDTO updated(Long id, CategoryDTO dto) {

        User requester = getAuthenticatedUser();

        Category existing = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id:" + id));

        boolean isOwner = existing.getOwner().getId().equals(requester.getId());
        boolean isAdmin = requester.getRole().name().equals("ADMIN");
        boolean isAllowed = existing.getAllowedUsers().contains(requester);

        if(!isOwner && !isAdmin && !isAllowed){
            throw new AccessDeniedException("You do not have permission to edit this category");
        }

        if(!existing.getName().equals(dto.name()) && categoryRepository.existsByName(dto.name())){
            throw new BadRequestException("Category already exists");
        }

        existing.setName(dto.name());
        existing.setDescription(dto.description());

        Category updated = categoryRepository.save(existing);

        return CategoryMapper.toDTO(updated);
    }

    @Override
    public void deleted(Long id) {

        User requester = getAuthenticatedUser();

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id:" + id));

        boolean isOwner = category.getOwner().getId().equals(requester.getId());
        boolean isAdmin = requester.getRole().name().equals("ADMIN");

        if(!isOwner && !isAdmin){
            throw new AccessDeniedException("You do not have permission to delete this category");
        }

        categoryRepository.deleteById(id);
    }
}
