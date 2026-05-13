package com.code.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.code.entity.Inventory;
import com.code.entity.Product;

public interface InventoryRepository
        extends JpaRepository<Inventory, Long> {

    Inventory findByProduct(Product product);

    void deleteByProduct(Product product);
}