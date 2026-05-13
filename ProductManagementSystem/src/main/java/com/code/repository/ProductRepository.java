package com.code.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.code.entity.Category;
import com.code.entity.Product;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
	List<Product> findByCategory(
            Category category);
}