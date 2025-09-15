package com.example.ecommerce_Java.service;

import com.example.ecommerce_Java.entity.CategoryEntity;
import com.example.ecommerce_Java.repository.CategoriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    @Autowired
    private CategoriesRepository categoriesRepository;

    public CategoryEntity updateCategory(Long id, String newName) {
        CategoryEntity category = categoriesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        category.setName(newName);

        return categoriesRepository.save(category);
    }
}
