package com.quizmaster;

import com.quizmaster.service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    private final UserService userService;

    // Constructor Injection
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Display Registration Page
    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    // Process Registration
    @PostMapping("/register")
    public String registerUser(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String confirmPassword,
            Model model,
            RedirectAttributes redirectAttributes) {

        // Check Password Match
        if (!password.equals(confirmPassword)) {

            model.addAttribute("error", "Passwords do not match!");

            return "register";
        }

        // Validate Password Length
        if (password.length() < 8 || password.length() > 72) {

            model.addAttribute(
                    "error",
                    "Password must contain between 8 and 72 characters!");

            return "register";
        }

        // Validate Full Name
        if (fullName.trim().isEmpty()) {

            model.addAttribute("error", "Full name is required!");

            return "register";
        }

        // Normalize Email
        email = email.trim().toLowerCase();

        try {

            // Register User
            userService.registerUser(
                    fullName.trim(),
                    email,
                    password);

            redirectAttributes.addFlashAttribute(
                    "success",
                    "Registration successful! Please sign in.");

            return "redirect:/login";

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());

            return "register";
        }
    }

    // Display Login Page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }
}