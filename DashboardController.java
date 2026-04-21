package com.jobportal.controller;

import com.jobportal.model.User;
import com.jobportal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    @Autowired
    private UserService userService;

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username).orElseThrow();
        
        if ("EMPLOYER".equals(user.getRole())) {
            return "redirect:/employer/dashboard";
        } else if ("STUDENT".equals(user.getRole())) {
            return "redirect:/student/dashboard";
        }
        return "redirect:/login";
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }
}
