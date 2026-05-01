package com.homexpert.service;

import com.homexpert.entity.Booking;
import com.homexpert.entity.Expert;
import com.homexpert.entity.User;
import com.homexpert.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private ExpertService expertService;
    
    @Autowired
    private ServiceService serviceService;
    
    public Booking createBooking(Booking booking) {
        // Auto-assign expert if not already assigned
        if (booking.getExpert() == null && booking.getService() != null) {
            Expert expert = expertService.assignExpertToBooking(booking.getService());
            if (expert != null) {
                booking.setExpert(expert);
                booking.setStatus(Booking.BookingStatus.ASSIGNED);
                booking.setExpertAssignedAt(LocalDateTime.now());
            }
        }
        return bookingRepository.save(booking);
    }
    
    public Optional<Booking> findById(Long id) {
        return bookingRepository.findById(id);
    }
    
    public Optional<Booking> findByBookingNumber(String bookingNumber) {
        return bookingRepository.findByBookingNumber(bookingNumber);
    }
    
    public List<Booking> findByUser(User user) {
        return bookingRepository.findByUserOrderByCreatedAtDesc(user);
    }
    
    public List<Booking> findByExpert(Expert expert) {
        return bookingRepository.findByExpertOrderByCreatedAtDesc(expert);
    }
    
    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }
    
    public Booking updateBooking(Booking booking) {
        return bookingRepository.save(booking);
    }
    
    public Booking acceptBooking(Long bookingId, Long expertId) {
        Booking booking = bookingRepository.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        if (booking.getExpert().getId().equals(expertId)) {
            booking.setStatus(Booking.BookingStatus.ACCEPTED);
            booking.setExpertAcceptedAt(LocalDateTime.now());
            return bookingRepository.save(booking);
        }
        throw new RuntimeException("Expert not authorized");
    }
    
    public Booking startWork(Long bookingId, Long expertId) {
        Booking booking = bookingRepository.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        if (booking.getExpert().getId().equals(expertId)) {
            booking.setStatus(Booking.BookingStatus.IN_PROGRESS);
            booking.setWorkStartedAt(LocalDateTime.now());
            return bookingRepository.save(booking);
        }
        throw new RuntimeException("Expert not authorized");
    }
    
    public Booking completeWork(Long bookingId, Long expertId) {
        Booking booking = bookingRepository.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        if (booking.getExpert().getId().equals(expertId)) {
            booking.setStatus(Booking.BookingStatus.COMPLETED);
            booking.setWorkCompletedAt(LocalDateTime.now());
            return bookingRepository.save(booking);
        }
        throw new RuntimeException("Expert not authorized");
    }
}
