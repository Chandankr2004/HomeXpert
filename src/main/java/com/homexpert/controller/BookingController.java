package com.homexpert.controller;

import com.homexpert.dto.BookingDTO;
import com.homexpert.entity.Booking;
import com.homexpert.entity.Service;
import com.homexpert.entity.User;
import com.homexpert.service.BookingService;
import com.homexpert.service.ServiceService;
import com.homexpert.service.UserService;
import com.homexpert.util.FileUploadUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Controller
@RequestMapping("/booking")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private ServiceService serviceService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/create")
    public String showBookingForm(@RequestParam(required = false) Long serviceId, Model model) {
        model.addAttribute("services", serviceService.findAllActiveServices());
        model.addAttribute("bookingDTO", new BookingDTO());
        if (serviceId != null) {
            model.addAttribute("selectedServiceId", serviceId);
        }
        return "booking/create";
    }
    
    @PostMapping("/create")
    public String createBooking(@Valid @ModelAttribute("bookingDTO") BookingDTO bookingDTO,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("services", serviceService.findAllActiveServices());
            return "booking/create";
        }
        
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            User user = userService.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            Service service = serviceService.findById(bookingDTO.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service not found"));
            
            Booking booking = new Booking();
            booking.setUser(user);
            booking.setService(service);
            booking.setProblemDescription(bookingDTO.getProblemDescription());
            booking.setAddress(bookingDTO.getAddress());
            booking.setCity(bookingDTO.getCity());
            booking.setState(bookingDTO.getState());
            booking.setPincode(bookingDTO.getPincode());
            booking.setLatitude(bookingDTO.getLatitude());
            booking.setLongitude(bookingDTO.getLongitude());
            booking.setPreferredTime(bookingDTO.getPreferredTime());
            booking.setEstimatedCost(bookingDTO.getEstimatedCost());
            
            // Handle image upload
            if (bookingDTO.getImage() != null && !bookingDTO.getImage().isEmpty()) {
                String imageUrl = FileUploadUtil.saveFile(bookingDTO.getImage());
                booking.setImageUrl(imageUrl);
            }
            
            Booking savedBooking = bookingService.createBooking(booking);
            
            return "redirect:/booking/details/" + savedBooking.getId();
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("services", serviceService.findAllActiveServices());
            return "booking/create";
        }
    }
    
    @GetMapping("/details/{id}")
    public String viewBookingDetails(@PathVariable Long id, Model model) {
        Booking booking = bookingService.findById(id)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        model.addAttribute("booking", booking);
        return "booking/details";
    }
    
    @GetMapping("/my-bookings")
    public String myBookings(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("bookings", bookingService.findByUser(user));
        return "booking/my-bookings";
    }
}
