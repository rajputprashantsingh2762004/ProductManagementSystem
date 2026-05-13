package com.code.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.code.entity.Address;
import com.code.entity.Cart;
import com.code.entity.CartItem;
import com.code.entity.Inventory;
import com.code.entity.Order;
import com.code.entity.OrderItem;
import com.code.entity.User;

import com.code.repository.CartItemRepository;
import com.code.repository.CartRepository;
import com.code.repository.InventoryRepository;
import com.code.repository.OrderItemRepository;
import com.code.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private CartService cartService;

    @Autowired
    private AddressService addressService;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    // PLACE ORDER
    public void placeOrder(
            User user,
            Long addressId) {

        Cart cart =
                cartService
                        .getCartByUser(user);

        // EMPTY CART VALIDATION
        if(cart == null ||
                cart.getCartItems().isEmpty()) {

            throw new RuntimeException(
                    "Cart is empty");
        }

        // INVENTORY VALIDATION
        for(CartItem item :
                cart.getCartItems()) {

            if(item.getQuantity()
                    >
                    item.getProduct()
                            .getInventory()
                            .getQuantity()) {

                throw new RuntimeException(

                        item.getProduct().getName()
                        +
                        " has insufficient inventory");
            }
        }

        Address address =
                addressService
                        .getAddressById(addressId);

        Order order =
                new Order();

        order.setUser(user);

        order.setAddress(address);

        double total = 0;

        List<OrderItem> orderItems =
                new ArrayList<>();

        // SAVE ORDER
        Order savedOrder =
                orderRepository.save(order);

        // SAVE ORDER ITEMS
        for(CartItem item :
                cart.getCartItems()) {

            OrderItem orderItem =
                    new OrderItem();

            orderItem.setOrder(savedOrder);

            orderItem.setProduct(
                    item.getProduct());

            orderItem.setQuantity(
                    item.getQuantity());

            orderItem.setPrice(
                    item.getProduct()
                            .getPrice());

            orderItemRepository
                    .save(orderItem);

            orderItems.add(orderItem);

            total +=
                    item.getQuantity()
                    *
                    item.getProduct()
                            .getPrice();

            // REDUCE INVENTORY
            Inventory inventory =
                    item.getProduct()
                            .getInventory();

            inventory.setQuantity(

                    inventory.getQuantity()
                    -
                    item.getQuantity());

            inventoryRepository
                    .save(inventory);
        }

        savedOrder.setOrderItems(
                orderItems);

        savedOrder.setTotalAmount(
                total);

        orderRepository.save(savedOrder);

        // CLEAR CART
        cartItemRepository
                .deleteAll(cart.getCartItems());

        cart.getCartItems().clear();

        cartRepository.save(cart);
    }

    // MY ORDERS
    public List<Order> getOrdersByUser(
            User user) {

        return orderRepository
                .findByUser(user);
    }

    // ALL ORDERS
    public List<Order> getAllOrders() {

        return orderRepository.findAll();
    }

    // DELETE ORDER
    public void deleteOrder(Long id) {

        orderRepository.deleteById(id);
    }
}