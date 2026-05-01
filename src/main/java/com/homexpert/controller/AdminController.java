package com.homexpert.controller;

import com.homexpert.entity.*;
import com.homexpert.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private ExpertService expertService;
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private ServiceService serviceService;
    
    @Autowired
    private ReviewService reviewService;
    
    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("totalUsers", userService.findAll().size());
        model.addAttribute("totalExperts", expertService.findAll().size());
        model.addAttribute("totalBookings", bookingService.findAll().size());
        model.addAttribute("totalServices", serviceService.findAll().size());
        return "admin/dashboard";
    }
    
    @GetMapping("/users")
    public String manageUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/users";
    }
    
    @GetMapping("/experts")
    public String manageExperts(Model model) {
        model.addAttribute("experts", expertService.findAll());
        return "admin/experts";
    }
    
    @GetMapping("/bookings")
    public String manageBookings(Model model) {
        model.addAttribute("bookings", bookingService.findAll());
        return "admin/bookings";
    }
    
    @GetMapping("/services")
    public String manageServices(Model model) {
        model.addAttribute("services", serviceService.findAll());
        model.addAttribute("service", new Service());
        return "admin/services";
    }
    
    @PostMapping("/services/create")
    public String createService(@ModelAttribute Service service) {
        serviceService.save(service);
        return "redirect:/admin/services";
    }
    
    @PostMapping("/services/{id}/delete")
    public String deleteService(@PathVariable Long id) {
        serviceService.deleteById(id);
        return "redirect:/admin/services";
    }
    
    @PostMapping("/experts/{id}/verify")
    public String verifyExpert(@PathVariable Long id) {
        Expert expert = expertService.findById(id)
            .orElseThrow(() -> new RuntimeException("Expert not found"));
        expert.setIsVerified(true);
        expertService.updateExpert(expert);
        return "redirect:/admin/experts";
    }
}
