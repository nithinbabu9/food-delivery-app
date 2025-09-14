package com.example.fooddelivery;


import com.example.fooddelivery.User;
import com.example.fooddelivery.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    // Show signup page
    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        model.addAttribute("user", new User());
        return "signup"; // templates/signup.html
    }

    // Handle signup
    @PostMapping("/signup")
    public String registerUser(@ModelAttribute("user") User user, Model model) {
        if (userRepository.findByEmail(user.getEmail()) != null) {
            model.addAttribute("error", "Email already registered!");
            return "signup";
        }
        userRepository.save(user);
        return "redirect:/auth/login";
    }

    // Show login page
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login"; // templates/login.html
    }

    // Handle login
    @PostMapping("/login")
    public String loginUser(@ModelAttribute("user") User user, Model model) {
        User dbUser = userRepository.findByEmail(user.getEmail());
        if (dbUser != null && dbUser.getPassword().equals(user.getPassword())) {
            // ✅ After successful login redirect to menu
            return "redirect:/menu";
        }
        model.addAttribute("error", "Invalid email or password");
        return "login";
    }

    // Logout (just redirects to login)
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/auth/login";
    }
}
