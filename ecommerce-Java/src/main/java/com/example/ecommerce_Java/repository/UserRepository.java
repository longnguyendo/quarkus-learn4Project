package com.example.ecommerce_Java.repository;

import com.example.ecommerce_Java.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
