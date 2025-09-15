package com.example.ecommerce_Java.repository;


import com.example.ecommerce_Java.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriesRepository extends JpaRepository<CategoryEntity, Long> {


}
