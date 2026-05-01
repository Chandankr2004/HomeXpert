package com.homexpert.service;

import com.homexpert.entity.Expert;
import com.homexpert.repository.ExpertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ExpertService {
    
    @Autowired
    private ExpertRepository expertRepository;
    
    @Autowired
    @Lazy
    private ReviewService reviewService;
    
    public Expert createExpert(Expert expert) {
        return expertRepository.save(expert);
    }
    
    public Optional<Expert> findById(Long id) {
        return expertRepository.findById(id);
    }
    
    public List<Expert> findAllAvailableExperts() {
        return expertRepository.findByIsAvailableTrue();
    }
    
    public List<Expert> findBestExpertsForService(com.homexpert.entity.Service service) {
        return expertRepository.findBestExpertsForService(service);
    }
    
    public Expert assignExpertToBooking(com.homexpert.entity.Service service) {
        List<Expert> experts = findBestExpertsForService(service);
        if (experts.isEmpty()) {
            return null;
        }
        // Return the first available expert (best rated)
        return experts.get(0);
    }
    
    public void updateExpertRating(Expert expert) {
        List<com.homexpert.entity.Review> reviews = reviewService.findByExpert(expert);
        if (reviews.isEmpty()) {
            expert.setAverageRating(BigDecimal.ZERO);
            expert.setTotalRatings(0);
        } else {
            double avgRating = reviews.stream()
                .mapToInt(com.homexpert.entity.Review::getRating)
                .average()
                .orElse(0.0);
            expert.setAverageRating(BigDecimal.valueOf(avgRating).setScale(2, RoundingMode.HALF_UP));
            expert.setTotalRatings(reviews.size());
        }
        expertRepository.save(expert);
    }
    
    public Expert updateExpert(Expert expert) {
        return expertRepository.save(expert);
    }
    
    public Optional<Expert> findByUser(com.homexpert.entity.User user) {
        return expertRepository.findByUser(user);
    }
    
    public List<Expert> findAll() {
        return expertRepository.findAll();
    }
}
