package com.code.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.code.entity.Cart;
import com.code.entity.CartItem;
import com.code.entity.Product;

public interface CartItemRepository
        extends JpaRepository<CartItem, Long> {

    Optional<CartItem>
    findByCartAndProduct(
            Cart cart,
            Product product);
    List<CartItem> findByProduct(Product product);

    void deleteByProduct(Product product);
}