package com.homexpert.controller;

import com.homexpert.entity.User;
import com.homexpert.service.BookingService;
import com.homexpert.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private BookingService bookingService;
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("user", user);
        model.addAttribute("bookings", bookingService.findByUser(user));
        
        // Redirect based on role
        if (user.getRole() == User.Role.ADMIN) {
            return "redirect:/admin/dashboard";
        } else if (user.getRole() == User.Role.EXPERT) {
            return "redirect:/expert/dashboard";
        }
        
        return "dashboard/user-dashboard";
    }
}
