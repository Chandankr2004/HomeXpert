package com.homexpert.controller;

import com.homexpert.entity.Booking;
import com.homexpert.entity.Expert;
import com.homexpert.entity.User;
import com.homexpert.service.BookingService;
import com.homexpert.service.ExpertService;
import com.homexpert.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/expert")
public class ExpertController {
    
    @Autowired
    private ExpertService expertService;
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/dashboard")
    public String expertDashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Expert expert = expertService.findByUser(user)
            .orElse(null);
        
        if (expert == null && user.getRole() == User.Role.EXPERT) {
            // Create expert profile if doesn't exist
            expert = new Expert();
            expert.setUser(user);
            expert = expertService.createExpert(expert);
        }
        
        if (expert != null) {
            model.addAttribute("expert", expert);
            model.addAttribute("bookings", bookingService.findByExpert(expert));
        }
        
        return "expert/dashboard";
    }
    
    @PostMapping("/booking/{bookingId}/accept")
    public String acceptBooking(@PathVariable Long bookingId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Expert expert = expertService.findByUser(user)
            .orElseThrow(() -> new RuntimeException("Expert not found"));
        
        bookingService.acceptBooking(bookingId, expert.getId());
        return "redirect:/expert/dashboard";
    }
    
    @PostMapping("/booking/{bookingId}/start")
    public String startWork(@PathVariable Long bookingId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Expert expert = expertService.findByUser(user)
            .orElseThrow(() -> new RuntimeException("Expert not found"));
        
        bookingService.startWork(bookingId, expert.getId());
        return "redirect:/expert/dashboard";
    }
    
    @PostMapping("/booking/{bookingId}/complete")
    public String completeWork(@PathVariable Long bookingId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Expert expert = expertService.findByUser(user)
            .orElseThrow(() -> new RuntimeException("Expert not found"));
        
        bookingService.completeWork(bookingId, expert.getId());
        return "redirect:/expert/dashboard";
    }
}
