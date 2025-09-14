package com.example.fooddelivery;

import com.example.fooddelivery.Order;
import com.example.fooddelivery.OrderItem;
import com.example.fooddelivery.FoodItem;
import com.example.fooddelivery.OrderRepository;
import com.example.fooddelivery.OrderItemRepository;
import com.example.fooddelivery.FoodItemRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private FoodItemRepository foodItemRepository;

    // Show order page
    @GetMapping("/order")
    public String showOrderForm(Model model) {
        model.addAttribute("foodItems", foodItemRepository.findAll());
        return "order"; // templates/order.html
    }

    // Place an order
    @PostMapping("/order")
    public String placeOrder(@RequestParam List<Long> foodItemIds, Model model) {
        Order order = new Order();
        orderRepository.save(order);

        for (Long foodItemId : foodItemIds) {
            FoodItem foodItem = foodItemRepository.findById(foodItemId).orElse(null);
            if (foodItem != null) {
                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(order);
                orderItem.setFoodItem(foodItem);
                orderItem.setQuantity(1); // default quantity = 1
                orderItemRepository.save(orderItem);
            }
        }

        model.addAttribute("message", "Order placed successfully!");
        return "order_success"; // templates/order_success.html
    }
}
