package com.smriti.demo.controller;

import com.smriti.demo.entity.user.User;
import com.smriti.demo.entity.user.UserRole;
import com.smriti.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
    

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        String username = authentication.getName();
        User user = userService.getUserByUsername(username).orElse(null);
        
        if (user != null) {
            model.addAttribute("user", user);
            
            // Get user role from authorities
            String role = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("");
            
            // Redirect to role-specific dashboard
            switch (role) {
                case "ADMIN":
                    return "redirect:/admin/dashboard";
                case "TEACHER":
                    return "redirect:/teacher/dashboard";
                case "STUDENT":
                    return "redirect:/student/dashboard";
                case "PARENT":
                    return "redirect:/parent/dashboard";
                default:
                    return "redirect:/login";
            }
        }
        
        return "redirect:/login";
    }
}