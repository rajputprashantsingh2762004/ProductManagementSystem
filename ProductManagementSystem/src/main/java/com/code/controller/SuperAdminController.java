package com.code.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.code.dto.CategoryDTO;
import com.code.entity.User;
import com.code.service.CategoryService;
import com.code.service.OrderService;
import com.code.service.UserService;

@Controller
@RequestMapping("/superadmin")
public class SuperAdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private OrderService orderService;

    // DASHBOARD
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute(
                "user",
                new User());

        model.addAttribute(
                "users",
                userService.getAllUsers());

        model.addAttribute(
                "category",
                new CategoryDTO());

        model.addAttribute(
                "categories",
                categoryService.getAllCategories());

        model.addAttribute(
                "orders",
                orderService.getAllOrders());

        return "superadmin-dashboard";
    }

    // SAVE USER
    @PostMapping("/save-user")
    public String saveUser(
            @ModelAttribute("user")
            User user,
            Model model) {

        try {

            userService
                    .saveUserBySuperAdmin(user);

            model.addAttribute(
                    "success",
                    "User saved successfully");

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    e.getMessage());
        }

        model.addAttribute(
                "users",
                userService.getAllUsers());

        model.addAttribute(
                "categories",
                categoryService.getAllCategories());

        model.addAttribute(
                "category",
                new CategoryDTO());

        model.addAttribute(
                "orders",
                orderService.getAllOrders());

        return "superadmin-dashboard";
    }

    // DELETE USER
    @GetMapping("/delete/{id}")
    public String deleteUser(
            @PathVariable Long id) {

        userService.deleteUser(id);

        return "redirect:/superadmin/dashboard";
    }

    // EDIT USER PAGE
    @GetMapping("/edit/{id}")
    public String editUser(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "user",
                userService.getUserById(id));

        return "edit-user";
    }

    // UPDATE USER
    @PostMapping("/update")
    public String updateUser(
            @ModelAttribute User user) {

        userService.updateUser(user);

        return "redirect:/superadmin/dashboard";
    }

    // DELETE ORDER
    @GetMapping("/delete-order/{id}")
    public String deleteOrder(
            @PathVariable Long id) {

        orderService.deleteOrder(id);

        return "redirect:/superadmin/dashboard";
    }
}