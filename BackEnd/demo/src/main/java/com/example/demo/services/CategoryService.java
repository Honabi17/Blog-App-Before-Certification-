package com.example.demo.services;

import com.example.demo.dto.CategoryDTO;
import java.util.List;

public interface CategoryService {

    CategoryDTO created(CategoryDTO dto);
    void givePermission(Long id, String email);

    List<CategoryDTO> findMyCategories();
    CategoryDTO findById(Long id);
    List<CategoryDTO> findAll();

    CategoryDTO updated (Long id, CategoryDTO dto);

    void deleted(Long id);
}
