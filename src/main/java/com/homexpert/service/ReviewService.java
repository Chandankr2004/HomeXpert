package com.homexpert.service;

import com.homexpert.entity.Booking;
import com.homexpert.entity.Expert;
import com.homexpert.entity.Review;
import com.homexpert.entity.User;
import com.homexpert.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ReviewService {
    
    @Autowired
    private ReviewRepository reviewRepository;
    
    @Autowired
    private ExpertService expertService;
    
    public Review createReview(Review review) {
        Review savedReview = reviewRepository.save(review);
        
        // Update expert rating
        if (savedReview.getExpert() != null) {
            expertService.updateExpertRating(savedReview.getExpert());
        }
        
        return savedReview;
    }
    
    public List<Review> findByExpert(Expert expert) {
        return reviewRepository.findByExpert(expert);
    }
    
    public List<Review> findByExpertOrderByCreatedAtDesc(Expert expert) {
        return reviewRepository.findByExpertOrderByCreatedAtDesc(expert);
    }
    
    public Optional<Review> findByBooking(Booking booking) {
        return reviewRepository.findAll().stream()
            .filter(r -> r.getBooking().getId().equals(booking.getId()))
            .findFirst();
    }
    
    public Optional<Review> findById(Long id) {
        return reviewRepository.findById(id);
    }
    
    public List<Review> findAll() {
        return reviewRepository.findAll();
    }
}
