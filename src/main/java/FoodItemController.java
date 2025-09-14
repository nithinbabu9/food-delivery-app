package com.example.fooddelivery;

import com.example.fooddelivery.FoodItem;
import com.example.fooddelivery.FoodItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class FoodItemController {

    @Autowired
    private FoodItemRepository foodItemRepository;

    // Show menu with all food items
    @GetMapping("/menu")
    public String viewMenu(Model model) {
        List<FoodItem> foodItems = foodItemRepository.findAll();
        model.addAttribute("foodItems", foodItems);
        return "menu"; // templates/menu.html
    }
}
