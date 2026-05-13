package com.code.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.code.dto.ProductDTO;
import com.code.entity.Product;
import com.code.service.CategoryService;
import com.code.service.InventoryService;
import com.code.service.ProductService;
import com.code.service.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private InventoryService inventoryService;
    @Autowired
    private UserService userService;

    // DASHBOARD
 // DASHBOARD
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("product",
                new ProductDTO());

        model.addAttribute("categories",
                categoryService.getAllCategories());

        model.addAttribute("products",
                productService.getAllProducts());

        model.addAttribute("inventories",
                inventoryService.getAllInventory());

        return "admin-dashboard";
    }
    // SAVE PRODUCT
    @PostMapping("/save-product")
    public String saveProduct(
            @Valid
            @ModelAttribute("product")
            ProductDTO productDTO,
            BindingResult result,
            Model model)
            throws IOException {

        if(result.hasErrors()) {

            model.addAttribute("categories",
                    categoryService.getAllCategories());

            model.addAttribute("products",
                    productService.getAllProducts());

            model.addAttribute("inventories",
                    inventoryService.getAllInventory());

            return "admin-dashboard";
        }

        productService.saveProduct(productDTO);

        return "redirect:/admin/dashboard";
    }

    // EDIT PRODUCT PAGE
    @GetMapping("/edit-product/{id}")
    public String editProduct(
            @PathVariable Long id,
            Model model) {

        Product product =
                productService.getProductById(id);

        ProductDTO dto =
                new ProductDTO();

        dto.setId(product.getId());

        dto.setName(product.getName());

        dto.setPrice(product.getPrice());

        dto.setCategoryId(
                product.getCategory().getId());

        model.addAttribute("product", dto);

        model.addAttribute("categories",
                categoryService.getAllCategories());

        return "edit-product";
    }

    // UPDATE PRODUCT
    @PostMapping("/update-product")
    public String updateProduct(
            @ModelAttribute("product")
            ProductDTO dto)
            throws IOException {

        productService.updateProduct(dto);

        return "redirect:/admin/dashboard";
    }

    // DELETE PRODUCT
    @GetMapping("/delete-product/{id}")
    public String deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);

        return "redirect:/admin/dashboard";
    }
}