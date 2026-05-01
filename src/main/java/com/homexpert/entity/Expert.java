package com.homexpert.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "experts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Expert {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    
    @Column(length = 1000)
    private String bio;
    
    @Column(name = "years_of_experience")
    private Integer yearsOfExperience;
    
    @Column(name = "hourly_rate")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal hourlyRate;
    
    @Column(name = "average_rating", precision = 3, scale = 2)
    private BigDecimal averageRating = BigDecimal.ZERO;
    
    @Column(name = "total_ratings")
    private Integer totalRatings = 0;
    
    @Column(name = "is_available")
    private Boolean isAvailable = true;
    
    @Column(name = "is_verified")
    private Boolean isVerified = false;
    
    @ManyToMany
    @JoinTable(
        name = "expert_services",
        joinColumns = @JoinColumn(name = "expert_id"),
        inverseJoinColumns = @JoinColumn(name = "service_id")
    )
    private List<Service> services = new ArrayList<>();
    
    @OneToMany(mappedBy = "expert", cascade = CascadeType.ALL)
    private List<Booking> bookings = new ArrayList<>();
    
    @OneToMany(mappedBy = "expert", cascade = CascadeType.ALL)
    private List<Review> reviews = new ArrayList<>();
}
