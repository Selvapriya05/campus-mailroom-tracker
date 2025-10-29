package com.campusmailroom.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class WebController {
    
    @GetMapping("/")
    public String index() {
        return "login";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @PostMapping("/login")
    public String handleLogin(@RequestParam String email, 
                            @RequestParam String password, 
                            @RequestParam String role, 
                            Model model) {
        // Simple authentication - in production, use proper authentication
        if ("admin@campus.edu".equals(email) && "password".equals(password)) {
            return "redirect:/dashboard";
        }
        model.addAttribute("error", "Invalid credentials");
        return "login";
    }
    
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
    
    @GetMapping("/packages")
    public String packages() {
        return "dashboard";
    }
    
    @GetMapping("/tracking")
    public String tracking() {
        return "dashboard";
    }
    
    @GetMapping("/users")
    public String users() {
        return "dashboard";
    }
    
    @GetMapping("/reports")
    public String reports() {
        return "dashboard";
    }
    
    @GetMapping("/settings")
    public String settings() {
        return "dashboard";
    }
}