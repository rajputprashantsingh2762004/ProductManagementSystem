package com.code.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.code.entity.Cart;
import com.code.entity.User;
import com.code.service.CartService;
import com.code.service.UserService;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    // VIEW CART
    @GetMapping
    public String viewCart(Model model) {

        User user =
                userService
                .getLoggedInUser();
        Cart cart =
                cartService
                .getCartByUser(user);

        model.addAttribute(
                "cart",
                cart);

        return "cart";
    }

    // ADD TO CART
    @PostMapping("/add")
    public String addToCart(
            @RequestParam Long productId) {

        User user =
                userService
                .getLoggedInUser();

        cartService.addToCart(
                user,
                productId);

        return "redirect:/user/dashboard";
    }

    // INCREASE
    @GetMapping("/increase/{id}")
    public String increase(
            @PathVariable Long id) {

        cartService
                .increaseQuantity(id);

        return "redirect:/cart";
    }

    // DECREASE
    @GetMapping("/decrease/{id}")
    public String decrease(
            @PathVariable Long id) {

        cartService
                .decreaseQuantity(id);

        return "redirect:/cart";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(
            @PathVariable Long id) {

    	cartService.deleteCartItem(id);

        return "redirect:/cart";
    }
}