package com.code.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.code.dto.InventoryDTO;
import com.code.entity.Inventory;
import com.code.service.InventoryService;

@Controller
@RequestMapping("/admin")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    // EDIT INVENTORY PAGE
    @GetMapping("/edit-inventory/{id}")
    public String editInventory(
            @PathVariable Long id,
            Model model) {

        Inventory inventory =
                inventoryService
                        .getInventoryById(id);

        InventoryDTO dto =
                new InventoryDTO();

        dto.setId(inventory.getId());

        dto.setProductId(
                inventory.getProduct().getId());

        dto.setQuantity(
                inventory.getQuantity());

        model.addAttribute(
                "inventory",
                dto);

        return "edit-inventory";
    }

    // UPDATE INVENTORY
    @PostMapping("/update-inventory")
    public String updateInventory(
            @ModelAttribute("inventory")
            InventoryDTO dto) {

        inventoryService
                .updateInventory(dto);

        return "redirect:/admin/dashboard";
    }

    // DELETE INVENTORY
    @GetMapping("/delete-inventory/{id}")
    public String deleteInventory(
            @PathVariable Long id) {

        inventoryService
                .deleteInventory(id);

        return "redirect:/admin/dashboard";
    }
 // ADD INVENTORY
    @PostMapping("/add-inventory")
    public String addInventory(

            @RequestParam Long productId,

            @RequestParam Integer quantity) {

        InventoryDTO dto =
                new InventoryDTO();

        dto.setProductId(productId);

        dto.setQuantity(quantity);

        inventoryService
                .saveInventory(dto);

        return "redirect:/admin/dashboard";
    }
}