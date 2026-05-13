package com.code.exception;

import com.code.dto.CategoryDTO;
import com.code.dto.UserDTO;
import com.code.entity.User;
import com.code.service.CategoryService;
import com.code.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private UserService userService;

    @Autowired
    private CategoryService categoryService;

    // LOGIN ERROR
    @ExceptionHandler(InvalidCredentialsException.class)
    public String handleInvalidCredentialsException(
            InvalidCredentialsException ex,
            Model model) {

        model.addAttribute("loginError",
                ex.getMessage());

        model.addAttribute("userDTO",
                new UserDTO());

        return "login";
    }

    // USER EXISTS
    @ExceptionHandler(UserAlreadyExistsException.class)
    public String handleUserAlreadyExistsException(
            UserAlreadyExistsException ex,
            Model model) {

        model.addAttribute("userError",
                ex.getMessage());

        model.addAttribute("user",
                new User());

        model.addAttribute("category",
                new CategoryDTO());

        model.addAttribute("users",
                userService.getAllUsers());

        model.addAttribute("categories",
                categoryService.getAllCategories());

        return "superadmin-dashboard";
    }

    // CATEGORY EXISTS
    @ExceptionHandler(CategoryAlreadyExistsException.class)
    public String handleCategoryAlreadyExistsException(
            CategoryAlreadyExistsException ex,
            Model model) {

        model.addAttribute("categoryError",
                ex.getMessage());

        model.addAttribute("user",
                new User());

        model.addAttribute("category",
                new CategoryDTO());

        model.addAttribute("users",
                userService.getAllUsers());

        model.addAttribute("categories",
                categoryService.getAllCategories());

        return "superadmin-dashboard";
    }

    // GLOBAL ERROR
    @ExceptionHandler(Exception.class)
    public String handleGlobalException(
            Exception ex,
            Model model) {

        model.addAttribute("globalError",
                ex.getMessage());

        return "error";
    }
}