package com.code.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.code.entity.User;
import com.code.service.OrderService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // PLACE ORDER
    @PostMapping("/place")
    public String placeOrder(

            @RequestParam Long addressId,

            HttpSession session) {

        User user =
                (User) session
                        .getAttribute("user");

        orderService.placeOrder(
                user,
                addressId);

        return "redirect:/order/my-orders";
    }

    // MY ORDERS
    @GetMapping("/my-orders")
    public String myOrders(
            Model model,
            HttpSession session) {

        User user =
                (User) session
                        .getAttribute("user");

        model.addAttribute(
                "orders",
                orderService
                        .getOrdersByUser(user));

        return "my-orders";
    }
}