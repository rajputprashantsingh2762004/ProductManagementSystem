package com.code.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.code.entity.Cart;
import com.code.entity.Order;
import com.code.entity.User;
import com.code.exception.InvalidCredentialsException;
import com.code.exception.UserAlreadyExistsException;
import com.code.repository.AddressRepository;
import com.code.repository.CartItemRepository;
import com.code.repository.CartRepository;
import com.code.repository.OrderItemRepository;
import com.code.repository.OrderRepository;
import com.code.repository.UserRepository;

import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private HttpSession session;

    // NORMAL USER REGISTRATION
    public User saveUser(User user) {

        User existingUser =
                userRepository.findByEmail(
                        user.getEmail());

        if(existingUser != null) {

            throw new UserAlreadyExistsException(
                    "User already exists with this email.");
        }

        user.setRole("USER");

        return userRepository.save(user);
    }

    // SUPERADMIN ADD USER
    public User saveUserBySuperAdmin(User user) {

        User existingUser =
                userRepository.findByEmail(
                        user.getEmail());

        if(existingUser != null) {

            throw new UserAlreadyExistsException(
                    "User already exists with this email.");
        }

        return userRepository.save(user);
    }

    // LOGIN
    public User login(
            String email,
            String password) {

        User user =
                userRepository.findByEmail(email);

        if(user == null) {

            throw new InvalidCredentialsException(
                    "Email not found");
        }

        if(!user.getPassword()
                .equals(password)) {

            throw new InvalidCredentialsException(
                    "Invalid Password");
        }

        session.setAttribute(
                "loggedInUser",
                user);

        return user;
    }

    // GET LOGGED IN USER
    public User getLoggedInUser() {

        return (User)
                session.getAttribute(
                        "loggedInUser");
    }

    // LOGOUT
    public void logout() {

        session.invalidate();
    }

    // GET ALL USERS
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    // GET USER BY ID
    public User getUserById(Long id) {

        return userRepository
                .findById(id)
                .orElse(null);
    }
 // UPDATE USER
    public User updateUser(User user) {

        User existingUser =
                userRepository.findById(user.getId())
                        .orElse(null);

        if(existingUser == null) {
            return null;
        }

        // UPDATE USERNAME
        existingUser.setUsername(
                user.getUsername());

        // UPDATE EMAIL
        existingUser.setEmail(
                user.getEmail());

        // UPDATE ROLE
        existingUser.setRole(
                user.getRole());

        // UPDATE PASSWORD ONLY IF ENTERED
        if(user.getPassword() != null &&
                !user.getPassword().trim().isEmpty()) {

            existingUser.setPassword(
                    user.getPassword());
        }

        return userRepository.save(existingUser);
    }

    // DELETE USER
    @Transactional
    public void deleteUser(Long id) {

        User user =
                userRepository.findById(id)
                        .orElse(null);

        if(user == null) {
            return;
        }

        // DELETE CART
        Cart cart =
                cartRepository.findByUser(user)
                        .orElse(null);

        if(cart != null) {

            if(cart.getCartItems() != null &&
                    !cart.getCartItems().isEmpty()) {

                cartItemRepository.deleteAll(
                        cart.getCartItems());
            }

            cartRepository.delete(cart);
        }

        // DELETE ORDER ITEMS + ORDERS
        List<Order> orders =
                orderRepository.findByUser(user);

        for(Order order : orders) {

            if(order.getOrderItems() != null &&
                    !order.getOrderItems().isEmpty()) {

                orderItemRepository.deleteAll(
                        order.getOrderItems());
            }

            orderRepository.delete(order);
        }

        // DELETE ADDRESSES
        addressRepository.deleteAll(
                addressRepository.findByUser(user));

        // DELETE USER
        userRepository.delete(user);
    }
}