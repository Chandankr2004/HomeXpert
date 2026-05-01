package com.homexpert.service;

import com.homexpert.entity.Booking;
import com.homexpert.entity.Payment;
import com.homexpert.repository.PaymentRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@Transactional
public class PaymentService {
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Value("${razorpay.key.id}")
    private String razorpayKeyId;
    
    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;
    
    private RazorpayClient getRazorpayClient() throws RazorpayException {
        return new RazorpayClient(razorpayKeyId, razorpayKeySecret);
    }
    
    public Payment createPaymentOrder(Booking booking, BigDecimal amount) {
        try {
            RazorpayClient razorpay = getRazorpayClient();
            
            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", amount.multiply(BigDecimal.valueOf(100)).intValue()); // Amount in paise
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", booking.getBookingNumber());
            
            Order order = razorpay.orders.create(orderRequest);
            
            Payment payment = new Payment();
            payment.setBooking(booking);
            payment.setAmount(amount);
            payment.setRazorpayOrderId(order.get("id"));
            payment.setStatus(Payment.PaymentStatus.PENDING);
            
            return paymentRepository.save(payment);
        } catch (RazorpayException e) {
            throw new RuntimeException("Failed to create payment order: " + e.getMessage());
        }
    }
    
    public Payment verifyPayment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature) {
        Payment payment = paymentRepository.findByRazorpayOrderId(razorpayOrderId)
            .orElseThrow(() -> new RuntimeException("Payment not found"));
        
        try {
            RazorpayClient razorpay = getRazorpayClient();
            
            // Verify signature
            JSONObject options = new JSONObject();
            options.put("razorpay_order_id", razorpayOrderId);
            options.put("razorpay_payment_id", razorpayPaymentId);
            options.put("razorpay_signature", razorpaySignature);
            
            boolean isValid = com.razorpay.Utils.verifyPaymentSignature(options, razorpayKeySecret);
            
            if (isValid) {
                payment.setRazorpayPaymentId(razorpayPaymentId);
                payment.setRazorpaySignature(razorpaySignature);
                payment.setStatus(Payment.PaymentStatus.COMPLETED);
                payment.setPaidAt(java.time.LocalDateTime.now());
            } else {
                payment.setStatus(Payment.PaymentStatus.FAILED);
            }
            
            return paymentRepository.save(payment);
        } catch (Exception e) {
            payment.setStatus(Payment.PaymentStatus.FAILED);
            return paymentRepository.save(payment);
        }
    }
    
    public Optional<Payment> findByBooking(Booking booking) {
        return paymentRepository.findAll().stream()
            .filter(p -> p.getBooking().getId().equals(booking.getId()))
            .findFirst();
    }
    
    public Optional<Payment> findByRazorpayOrderId(String razorpayOrderId) {
        return paymentRepository.findByRazorpayOrderId(razorpayOrderId);
    }
    
    public Optional<Payment> findById(Long id) {
        return paymentRepository.findById(id);
    }
}
