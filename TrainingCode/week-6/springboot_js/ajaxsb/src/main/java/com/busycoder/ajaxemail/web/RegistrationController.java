package com.busycoder.ajaxemail.web;

import com.busycoder.ajaxemail.model.User;
import com.busycoder.ajaxemail.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
public class RegistrationController {

    private final UserRepository userRepository;

    public RegistrationController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String showRegistrationForm(Model model) {
        model.addAttribute("cities", new String[]{
                "Delhi", "Mumbai", "Bengaluru", "Chennai", "Hyderabad",
                "Kolkata", "Pune", "Jaipur", "Lucknow", "Ahmedabad"
        });
        return "register";
    }

    @GetMapping("/api/check-email")
    @ResponseBody
    public Map<String, Object> checkEmail(@RequestParam String email) {
        String normalizedEmail = email.trim().toLowerCase();
        boolean exists = userRepository.existsByEmailIgnoreCase(normalizedEmail);
        return Map.of(
                "email", normalizedEmail,
                "available", !exists,
                "message", exists
                        ? "This email is already registered."
                        : "Email is available."
        );
    }

    @PostMapping("/register")
    public String register(@RequestParam String fullName,
                           @RequestParam String email,
                           @RequestParam String city,
                           Model model) {
        String normalizedEmail = email.trim().toLowerCase();

        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            model.addAttribute("error", "This email is already registered. Please use another email.");
            model.addAttribute("fullName", fullName);
            model.addAttribute("email", email);
            model.addAttribute("city", city);
            model.addAttribute("cities", new String[]{
                    "Delhi", "Mumbai", "Bengaluru", "Chennai", "Hyderabad",
                    "Kolkata", "Pune", "Jaipur", "Lucknow", "Ahmedabad"
            });
            return "register";
        }

        try {
            userRepository.save(new User(fullName.trim(), normalizedEmail, city));
        } catch (DataIntegrityViolationException ex) {
            // Database uniqueness is the final guard against simultaneous duplicate submissions.
            model.addAttribute("error", "This email was just registered. Please use another email.");
            model.addAttribute("fullName", fullName);
            model.addAttribute("email", email);
            model.addAttribute("city", city);
            model.addAttribute("cities", new String[]{
                    "Delhi", "Mumbai", "Bengaluru", "Chennai", "Hyderabad",
                    "Kolkata", "Pune", "Jaipur", "Lucknow", "Ahmedabad"
            });
            return "register";
        }

        model.addAttribute("registeredName", fullName);
        model.addAttribute("registeredEmail", normalizedEmail);
        return "success";
    }
}
