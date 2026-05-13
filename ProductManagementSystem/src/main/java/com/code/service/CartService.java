package com.code.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.code.entity.Cart;
import com.code.entity.CartItem;
import com.code.entity.Product;
import com.code.entity.User;
import com.code.repository.CartItemRepository;
import com.code.repository.CartRepository;
import com.code.repository.ProductRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    // GET CART BY USER
    public Cart getCartByUser(User user) {

    	Cart cart =
    	        cartRepository
    	                .findByUser(user)
    	                .orElse(null);

        // CREATE CART IF NOT EXISTS
        if(cart == null) {

            cart = new Cart();

            cart.setUser(user);

            cart =
                    cartRepository.save(cart);
        }

        return cart;
    }

    // ADD PRODUCT TO CART
    public void addToCart(
            User user,
            Long productId) {

        Cart cart =
                getCartByUser(user);

        Product product =
                productRepository
                        .findById(productId)
                        .orElse(null);

        if(product == null) {
            return;
        }

        CartItem existingItem = null;

        for(CartItem item : cart.getCartItems()) {

            if(item.getProduct()
                    .getId()
                    .equals(productId)) {

                existingItem = item;
                break;
            }
        }

        // IF PRODUCT ALREADY EXISTS
        if(existingItem != null) {

            existingItem.setQuantity(
                    existingItem.getQuantity() + 1);

            cartItemRepository.save(existingItem);

        } else {

            CartItem cartItem =
                    new CartItem();

            cartItem.setCart(cart);

            cartItem.setProduct(product);

            cartItem.setQuantity(1);

            cartItemRepository.save(cartItem);
        }
    }

    // GET CART ITEMS
    public List<CartItem> getCartItems(User user) {

        Cart cart =
                getCartByUser(user);

        return cart.getCartItems();
    }

    // ADD QUANTITY
    public void increaseQuantity(Long cartItemId) {

        CartItem item =
                cartItemRepository
                        .findById(cartItemId)
                        .orElse(null);

        if(item != null) {

            item.setQuantity(
                    item.getQuantity() + 1);

            cartItemRepository.save(item);
        }
    }

    // REMOVE ONE QUANTITY
    public void decreaseQuantity(Long cartItemId) {

        CartItem item =
                cartItemRepository
                        .findById(cartItemId)
                        .orElse(null);

        if(item != null) {

            if(item.getQuantity() > 1) {

                item.setQuantity(
                        item.getQuantity() - 1);

                cartItemRepository.save(item);

            } else {

                cartItemRepository.delete(item);
            }
        }
    }

    // DELETE FULL PRODUCT
    public void deleteCartItem(Long cartItemId) {

        cartItemRepository.deleteById(cartItemId);
    }

    // CLEAR CART
    public void clearCart(User user) {

        Cart cart =
                getCartByUser(user);

        cartItemRepository
                .deleteAll(cart.getCartItems());
    }

    // TOTAL PRICE
    public Double getTotalPrice(User user) {

        List<CartItem> items =
                getCartItems(user);

        double total = 0;

        for(CartItem item : items) {

            total +=
                    item.getProduct().getPrice()
                    * item.getQuantity();
        }

        return total;
    }
}