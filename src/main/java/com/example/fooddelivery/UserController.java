package com.example.fooddelivery;

import com.example.fooddelivery.User;
import com.example.fooddelivery.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Show signup form
    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        model.addAttribute("user", new User());
        return "signup"; // maps to signup.html (templates/signup.html)
    }

    // Handle signup form submission
    @PostMapping("/signup")
    public String registerUser(@ModelAttribute("user") User user) {
        userRepository.save(user);
        return "redirect:/login";
    }

    // Show login form
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login"; // maps to login.html (templates/login.html)
    }

    // Handle login (basic example, no password encryption yet)
    @PostMapping("/login")
    public String loginUser(@ModelAttribute("user") User user, Model model) {
        User dbUser = userRepository.findByEmail(user.getEmail());
        if (dbUser != null && dbUser.getPassword().equals(user.getPassword())) {
            return "redirect:/menu"; // success → go to food menu
        }
        model.addAttribute("error", "Invalid credentials");
        return "login";
    }
}
