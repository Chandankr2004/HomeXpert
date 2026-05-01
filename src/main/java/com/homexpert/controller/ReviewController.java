package com.homexpert.controller;

import com.homexpert.dto.ReviewDTO;
import com.homexpert.entity.Booking;
import com.homexpert.entity.Review;
import com.homexpert.entity.User;
import com.homexpert.service.BookingService;
import com.homexpert.service.ReviewService;
import com.homexpert.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/review")
public class ReviewController {
    
    @Autowired
    private ReviewService reviewService;
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/create/{bookingId}")
    public String showReviewForm(@PathVariable Long bookingId, Model model) {
        Booking booking = bookingService.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        // Check if review already exists
        if (reviewService.findByBooking(booking).isPresent()) {
            return "redirect:/booking/my-bookings";
        }
        
        ReviewDTO reviewDTO = new ReviewDTO();
        reviewDTO.setBookingId(bookingId);
        
        model.addAttribute("reviewDTO", reviewDTO);
        model.addAttribute("booking", booking);
        return "review/create";
    }
    
    @PostMapping("/create")
    public String createReview(@Valid @ModelAttribute("reviewDTO") ReviewDTO reviewDTO,
                              BindingResult result,
                              Model model) {
        if (result.hasErrors()) {
            Booking booking = bookingService.findById(reviewDTO.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));
            model.addAttribute("booking", booking);
            return "review/create";
        }
        
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            User user = userService.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            Booking booking = bookingService.findById(reviewDTO.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));
            
            Review review = new Review();
            review.setBooking(booking);
            review.setExpert(booking.getExpert());
            review.setUser(user);
            review.setRating(reviewDTO.getRating());
            review.setComment(reviewDTO.getComment());
            
            reviewService.createReview(review);
            
            return "redirect:/booking/my-bookings";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            Booking booking = bookingService.findById(reviewDTO.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));
            model.addAttribute("booking", booking);
            return "review/create";
        }
    }
}
