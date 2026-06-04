package com.kunaltrading.beverages.controller;

import com.kunaltrading.beverages.service.AuthService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    // --- Login ---
    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpServletResponse response,
                        Model model) {
        try {
            String token = authService.login(email, password);
            addJwtCookie(response, token);          // Store JWT in cookie
            return "redirect:/products";            // Go to products after login
        } catch (Exception e) {
            model.addAttribute("error", "Invalid email or password");
            return "auth/login";
        }
    }

    // --- Register ---
    @GetMapping("/register")
    public String registerPage() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String fullName,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String businessName,
                           @RequestParam String phone,
                           HttpServletResponse response,
                           Model model) {
        try {
            String token = authService.register(fullName, email, password, businessName, phone);
            addJwtCookie(response, token);
            return "redirect:/products";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "auth/register";
        }
    }

    // --- Logout ---
    @GetMapping("/logout")
    public String logout(HttpServletResponse response) {
        // Delete the cookie by setting maxAge to 0
        Cookie cookie = new Cookie("jwt", null);
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);
        return "redirect:/auth/login";
    }

    // Helper method to set JWT cookie
    private void addJwtCookie(HttpServletResponse response, String token) {
        Cookie cookie = new Cookie("jwt", token);
        cookie.setHttpOnly(true);   // JS cannot access it (XSS protection)
        cookie.setPath("/");
        cookie.setMaxAge(86400);    // 24 hours
        response.addCookie(cookie);
    }
}