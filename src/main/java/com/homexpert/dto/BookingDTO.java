package com.homexpert.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class BookingDTO {
    private Long serviceId;
    private String problemDescription;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private Double latitude;
    private Double longitude;
    private LocalDateTime preferredTime;
    private MultipartFile image;
    private BigDecimal estimatedCost;
}
