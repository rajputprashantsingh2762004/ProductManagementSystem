package com.code.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.code.service.CategoryService;
import com.code.service.ProductService;

@Controller
public class UserDashboardController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    // USER DASHBOARD
    @GetMapping("/user/dashboard")
    public String userDashboard(

            @RequestParam(
                    required = false)
            Long categoryId,

            Model model) {

        // FILTER PRODUCTS
        if(categoryId != null) {

            model.addAttribute(
                    "products",

                    productService
                    .getProductsByCategory(
                            categoryId));

        } else {

            model.addAttribute(
                    "products",

                    productService
                    .getAllProducts());
        }

        // ALL CATEGORIES
        model.addAttribute(
                "categories",

                categoryService
                .getAllCategories());

        return "user-dashboard";
    }
}