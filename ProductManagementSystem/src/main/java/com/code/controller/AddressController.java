package com.code.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.code.dto.AddressDTO;
import com.code.entity.User;
import com.code.service.AddressService;
import com.code.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @Autowired
    private UserService userService;

    // ADDRESS PAGE
    @GetMapping
    public String addressPage(Model model) {

        model.addAttribute(
                "address",
                new AddressDTO());

        return "address";
    }

    // SAVE ADDRESS
    @PostMapping("/save")
    public String saveAddress(

            @ModelAttribute("address")
            AddressDTO dto,

            HttpSession session) {

        User user =
                (User) session.getAttribute("user");

        addressService.saveAddress(dto, user);

        return "redirect:/user/dashboard";
    }
}