package com.example.ecommerce_Java.controller;

import com.example.ecommerce_Java.entity.CategoryEntity;
import com.example.ecommerce_Java.repository.CategoriesRepository;
import com.example.ecommerce_Java.service.CategoryService;
import org.apache.catalina.startup.UserConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoriesRepository categoriesRepository;

    public CategoryController(CategoriesRepository categoriesRepository) {
        this.categoriesRepository = categoriesRepository;
    }

    @GetMapping
    public List<CategoryEntity> getAllCategories() {
        return categoriesRepository.findAll();
    }

    @PostMapping
    public CategoryEntity createCategory(@RequestBody CategoryEntity category) {
        return categoriesRepository.save(category);
    }

    @Autowired
    public CategoryService categoryService;

    @PutMapping("/{id}")
    public ResponseEntity<CategoryEntity> updateCategory(
            @PathVariable Long id,
            @RequestBody CategoryEntity categoryRequest
    ){
        CategoryEntity updateCategory = categoryService.updateCategory(id , categoryRequest.getName());
        return ResponseEntity.ok(updateCategory);
    }
}
