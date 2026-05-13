package com.code.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.code.entity.Cart;
import com.code.entity.User;
import com.code.service.AddressService;
import com.code.service.CartService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private CartService cartService;

    @Autowired
    private AddressService addressService;

    // CHECKOUT PAGE
    @GetMapping
    public String checkoutPage(
            Model model,
            HttpSession session) {

        User user =
                (User) session
                        .getAttribute("user");

        Cart cart =
                cartService.getCartByUser(user);

        // EMPTY CART VALIDATION
        if(cart == null ||
                cart.getCartItems().isEmpty()) {

            return "redirect:/cart";
        }

        double total = 0;

        for(var item : cart.getCartItems()) {

            total +=
                    item.getQuantity()
                    *
                    item.getProduct().getPrice();
        }

        model.addAttribute("cart", cart);

        model.addAttribute("total", total);

        model.addAttribute(
                "addresses",
                addressService
                        .getUserAddresses(user));

        return "checkout";
    }
}