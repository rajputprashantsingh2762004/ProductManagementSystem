package com.code.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.code.dto.InventoryDTO;
import com.code.entity.Inventory;
import com.code.entity.Product;
import com.code.repository.InventoryRepository;
import com.code.repository.ProductRepository;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private ProductRepository productRepository;

    // GET ALL INVENTORY
    public List<Inventory> getAllInventory() {

        return inventoryRepository.findAll();
    }

    // ADD INVENTORY QUANTITY
    public void saveInventory(
            InventoryDTO dto) {

        Product product =
                productRepository.findById(
                        dto.getProductId())
                        .orElse(null);

        if(product == null) {
            return;
        }

        // FIND EXISTING INVENTORY
        Inventory inventory =
                inventoryRepository
                        .findByProduct(product);

        // IF INVENTORY EXISTS
        if(inventory != null) {

            inventory.setQuantity(
                    inventory.getQuantity()
                    + dto.getQuantity());

            inventoryRepository.save(inventory);

        } else {

            // CREATE NEW ONLY IF NOT EXISTS
            Inventory newInventory =
                    new Inventory();

            newInventory.setProduct(product);

            newInventory.setQuantity(
                    dto.getQuantity());

            inventoryRepository.save(
                    newInventory);
        }
    }

    // GET INVENTORY BY ID
    public Inventory getInventoryById(
            Long id) {

        return inventoryRepository
                .findById(id)
                .orElse(null);
    }

    // UPDATE INVENTORY
    public void updateInventory(
            InventoryDTO dto) {

        Inventory inventory =
                getInventoryById(dto.getId());

        if(inventory == null) {
            return;
        }

        inventory.setQuantity(
                dto.getQuantity());

        inventoryRepository.save(inventory);
    }

    // DELETE INVENTORY
    public void deleteInventory(
            Long id) {

        inventoryRepository.deleteById(id);
    }
}