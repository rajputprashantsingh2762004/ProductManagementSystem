package com.code.controller;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.code.dto.CategoryDTO;
import com.code.entity.Category;
import com.code.entity.User;
import com.code.service.CategoryService;
import com.code.service.UserService;

@Controller
@RequestMapping("/superadmin")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UserService userService;
 

    // SAVE CATEGORY
    @PostMapping("/save-category")
    public String saveCategory(
            @Valid
            @ModelAttribute("category")
            CategoryDTO dto,

            BindingResult result,

            Model model) {

        if(result.hasErrors()) {

            model.addAttribute("user",
                    new User());

            model.addAttribute("users",
                    userService.getAllUsers());

            model.addAttribute("categories",
                    categoryService.getAllCategories());

            return "superadmin-dashboard";
        }

        categoryService.saveCategory(dto);

        return "redirect:/superadmin/dashboard";
    }

    // DELETE CATEGORY
    @GetMapping("/delete-category/{id}")
    public String deleteCategory(
            @PathVariable Long id) {

        categoryService.deleteCategory(id);

        return "redirect:/superadmin/dashboard";
    }

    // EDIT CATEGORY PAGE
    @GetMapping("/edit-category/{id}")
    public String editCategory(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("category",
                categoryService.getCategoryById(id));

        return "edit-category";
    }

    // UPDATE CATEGORY
    @PostMapping("/update-category")
    public String updateCategory(
            @ModelAttribute Category category) {

        categoryService.updateCategory(category);

        return "redirect:/superadmin/dashboard";
    }
}