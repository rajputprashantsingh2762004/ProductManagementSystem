package com.code.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.code.dto.UserDTO;
import com.code.entity.User;
import com.code.service.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // LOGIN PAGE
    @GetMapping("/")
    public String loginPage(Model model) {

        model.addAttribute(
                "userDTO",
                new UserDTO());

        return "login";
    }

    // REGISTER PAGE
    @GetMapping("/register")
    public String registerPage(
            Model model) {

        model.addAttribute(
                "user",
                new User());

        return "register";
    }

    // LOGOUT
    @GetMapping("/logout")
    public String logout(
            HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }

    // REGISTER USER
    @PostMapping("/register")
    public String registerUser(

            @Valid
            @ModelAttribute("user")
            User user,

            BindingResult result,

            Model model) {

        if(result.hasErrors()) {

            return "register";
        }

        try {

            userService.saveUser(user);

            model.addAttribute(
                    "success",
                    "Registration Successful");

            model.addAttribute(
                    "user",
                    new User());

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    e.getMessage());
        }

        return "register";
    }

    // LOGIN USER
    @PostMapping("/login")
    public String login(

            @Valid
            @ModelAttribute("userDTO")
            UserDTO userDTO,

            BindingResult result,

            HttpSession session,

            Model model) {

        if(result.hasErrors()) {

            return "login";
        }

        try {

            User user =
                    userService.login(

                            userDTO.getEmail(),

                            userDTO.getPassword());

            // IMPORTANT FIX
            session.setAttribute(
                    "user",
                    user);

            // ADMIN
            if(user.getRole()
                    .equalsIgnoreCase("ADMIN")) {

                return "redirect:/admin/dashboard";
            }

            // SUPER ADMIN
            if(user.getRole()
                    .equalsIgnoreCase("SUPERADMIN")) {

                return "redirect:/superadmin/dashboard";
            }

            // USER
            return "redirect:/user/dashboard";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    e.getMessage());

            return "login";
        }
    }
}