package com.homexpert.repository;

import com.homexpert.entity.Booking;
import com.homexpert.entity.User;
import com.homexpert.entity.Expert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByBookingNumber(String bookingNumber);
    List<Booking> findByUser(User user);
    List<Booking> findByExpert(Expert expert);
    List<Booking> findByStatus(Booking.BookingStatus status);
    List<Booking> findByUserOrderByCreatedAtDesc(User user);
    List<Booking> findByExpertOrderByCreatedAtDesc(Expert expert);
}
