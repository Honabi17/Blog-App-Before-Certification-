package com.example.demo.repositories;

import com.example.demo.entity.Category;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository repository;

    @Test
    void shouldSaveCategory(){

        Category category = new Category();
        category.setName("Tech");
        category.setDescription("Tecnologia");

        Category saved = repository.save(category);

        Assertions.assertTrue(repository.findById(saved.getId()).isPresent());
    }

    @Test
    void shouldCheckExistsByName(){

        Category category = new Category();
        category.setName("Tech");
        category.setDescription("Tecnologia");

        repository.save(category);

        Assertions.assertTrue(repository.existsByName("Tech"));
    }
}
