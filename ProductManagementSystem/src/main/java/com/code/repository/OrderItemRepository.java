package com.code.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.code.entity.OrderItem;
import com.code.entity.Product;

public interface OrderItemRepository
        extends JpaRepository<OrderItem, Long> {
	void deleteByProduct(Product product);
}