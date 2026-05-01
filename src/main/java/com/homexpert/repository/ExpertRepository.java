package com.homexpert.repository;

import com.homexpert.entity.Expert;
import com.homexpert.entity.Service;
import com.homexpert.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExpertRepository extends JpaRepository<Expert, Long> {
    List<Expert> findByIsAvailableTrue();
    List<Expert> findByServicesContaining(Service service);
    List<Expert> findByIsAvailableTrueAndIsVerifiedTrue();
    Optional<Expert> findByUser(User user);
    
    @Query("SELECT e FROM Expert e WHERE e.isAvailable = true AND e.isVerified = true " +
           "AND :service MEMBER OF e.services " +
           "ORDER BY e.averageRating DESC, e.totalRatings DESC")
    List<Expert> findBestExpertsForService(@Param("service") Service service);
}
