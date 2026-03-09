package com.example.demo.services;

import com.example.demo.dto.CategoryDTO;
import com.example.demo.entity.Person;
import com.example.demo.entity.User;
import com.example.demo.entity.enums.Role;
import com.example.demo.exceptions.BadRequestException;
import com.example.demo.fakes.FakeCategoryRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.impl.CategoryServiceImpl;
import org.springframework.security.core.Authentication;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.Optional;

public class CategoryServiceTest {

    private CategoryServiceImpl service;
    private FakeCategoryRepository repository;
    private UserRepository userRepository;

    @BeforeEach
    void setup() {
        repository = new FakeCategoryRepository();
        userRepository = Mockito.mock(UserRepository.class);
        service = new CategoryServiceImpl(repository, userRepository);

        mockAuthenticatedUser();
    }

    private void mockAuthenticatedUser() {
        Person p = new Person();
        p.setEmail("john@blog.com");

        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setUsername("John");
        mockUser.setPerson(p);
        mockUser.setRole(Role.USER);

        Authentication auth = Mockito.mock(Authentication.class);
        Mockito.when(auth.getName()).thenReturn("John");

        SecurityContext context = Mockito.mock(SecurityContext.class);
        Mockito.when(context.getAuthentication()).thenReturn(auth);

        SecurityContextHolder.setContext(context);

        Mockito.when(userRepository.findByUsername("John"))
                .thenReturn(Optional.of(mockUser));
    }

    private CategoryDTO createCategoryDTO(String name, String description) {
        return new CategoryDTO(null, name, description);
    }

    private CategoryDTO saveCategory(String name, String description) {
        return service.created(createCategoryDTO(name, description));
    }

    @Test
    void shouldCreateCategory() {
        CategoryDTO dto = createCategoryDTO("Tech", "Technology");

        CategoryDTO result = service.created(dto);

        Assertions.assertNotNull(result.id());
        Assertions.assertEquals("Tech", result.name());
    }

    @Test
    void shouldThrowWhenCategoryAlreadyExists() {
        saveCategory("Tech", "Technology");

        Assertions.assertThrows(BadRequestException.class, () -> {
            saveCategory("Tech", "Technology");
        });
    }

    @Test
    void shouldFindCategoryById() {
        CategoryDTO saved = saveCategory("Tech", "Technology");
        CategoryDTO found = service.findById(saved.id());

        Assertions.assertEquals(saved.id(), found.id());
    }
}