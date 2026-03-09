package com.example.demo.controllers;

import com.example.demo.dto.CategoryDTO;
import com.example.demo.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){

        this.categoryService = categoryService;
    }

    @PostMapping
    public ResponseEntity<CategoryDTO> created(@Valid @RequestBody CategoryDTO dto){

        CategoryDTO created = categoryService.created(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/{id}/permissions")
    public ResponseEntity<?> givePermissions(@PathVariable Long id, @RequestBody Map<String, String> body){

        categoryService.givePermission(id, body.get("email"));

        return ResponseEntity.ok("Permission granted");
    }

    @GetMapping("/myCategories")
    public ResponseEntity<List<CategoryDTO>> findMyCategories(){
        return ResponseEntity.ok(categoryService.findMyCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> findById(@PathVariable Long id){

        CategoryDTO foundCategory = categoryService.findById(id);

        return ResponseEntity.ok(foundCategory);
    }

    @GetMapping
    public ResponseEntity<List<CategoryDTO>> findAll(){

        List<CategoryDTO> categories = categoryService.findAll();

        return ResponseEntity.ok(categories);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryDTO> updated(
            @PathVariable Long id,
            @Valid @RequestBody CategoryDTO dto){

        CategoryDTO update = categoryService.updated(id, dto);

        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CategoryDTO> deleted(@PathVariable Long id){

        categoryService.deleted(id);

        return ResponseEntity.noContent().build();
    }
}
