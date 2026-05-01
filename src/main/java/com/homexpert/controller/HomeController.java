package com.homexpert.controller;

import com.homexpert.entity.User;
import com.homexpert.service.ServiceService;
import com.homexpert.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {
    
    @Autowired
    private ServiceService serviceService;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("services", serviceService.findAllActiveServices());
        return "index";
    }
    
    @GetMapping("/home")
    public String homePage(Model model) {
        model.addAttribute("services", serviceService.findAllActiveServices());
        return "index";
    }
    
    @GetMapping("/register")
    public String showRegistrationForm(Model model, HttpServletRequest request) {
        model.addAttribute("user", new User());
        // Clear any error parameters from Spring Security
        model.addAttribute("error", null);
        return "register";
    }
    
    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") User user, 
                              BindingResult result, 
                              Model model,
                              HttpServletRequest request) {
        // Remove any Spring Security error parameters
        if (result.hasErrors()) {
            // Filter out "Bad credentials" errors
            result.getAllErrors().removeIf(error -> 
                error.getDefaultMessage() != null && 
                error.getDefaultMessage().toLowerCase().contains("bad credentials")
            );
            return "register";
        }
        
        try {
            user.setRole(User.Role.USER);
            userService.registerUser(user);
            
            // Redirect to login page with success message
            return "redirect:/login?registered=true";
        } catch (RuntimeException e) {
            // Show specific error message
            model.addAttribute("errorMessage", e.getMessage());
            return "register";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Registration failed: " + e.getMessage());
            return "register";
        }
    }
    
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }
}
