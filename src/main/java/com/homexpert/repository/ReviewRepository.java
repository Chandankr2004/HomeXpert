package com.homexpert.repository;

import com.homexpert.entity.Review;
import com.homexpert.entity.Expert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByExpert(Expert expert);
    List<Review> findByExpertOrderByCreatedAtDesc(Expert expert);
}
