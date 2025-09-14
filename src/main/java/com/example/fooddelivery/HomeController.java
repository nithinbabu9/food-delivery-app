package com.example.fooddelivery;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/")
    public String homePage(Model model) {
        // Example list of restaurants
        List<String> restaurants = List.of(
                "Pizza Palace",
                "Burger Hub",
                "Sushi World",
                "Cafe Delight",
                "Taco Town"
        );

        // Example featured meals
        List<String> featuredMeals = List.of(
                "Margherita Pizza",
                "Cheeseburger",
                "California Roll",
                "Chocolate Cake",
                "Beef Taco"
        );

        // Add data to the model
        model.addAttribute("restaurants", restaurants);
        model.addAttribute("featuredMeals", featuredMeals);

        // Thymeleaf template: home.html
        return "home";
    }
}

