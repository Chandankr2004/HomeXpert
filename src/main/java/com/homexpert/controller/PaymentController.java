package com.homexpert.controller;

import com.homexpert.entity.Booking;
import com.homexpert.entity.Payment;
import com.homexpert.service.BookingService;
import com.homexpert.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @Autowired
    private BookingService bookingService;
    
    @GetMapping("/create/{bookingId}")
    public String createPayment(@PathVariable Long bookingId, Model model) {
        Booking booking = bookingService.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        Payment payment = paymentService.createPaymentOrder(booking, booking.getEstimatedCost());
        
        model.addAttribute("payment", payment);
        model.addAttribute("booking", booking);
        model.addAttribute("razorpayKeyId", "your_razorpay_key_id"); // Should be from config
        
        return "payment/payment";
    }
    
    @PostMapping("/verify")
    @ResponseBody
    public String verifyPayment(@RequestParam String razorpayOrderId,
                                @RequestParam String razorpayPaymentId,
                                @RequestParam String razorpaySignature) {
        try {
            Payment payment = paymentService.verifyPayment(razorpayOrderId, razorpayPaymentId, razorpaySignature);
            if (payment.getStatus() == Payment.PaymentStatus.COMPLETED) {
                return "Payment successful";
            } else {
                return "Payment failed";
            }
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    @GetMapping("/success")
    public String paymentSuccess(@RequestParam String orderId, Model model) {
        Payment payment = paymentService.findByRazorpayOrderId(orderId)
            .orElseThrow(() -> new RuntimeException("Payment not found"));
        
        model.addAttribute("payment", payment);
        return "payment/success";
    }
    
    @GetMapping("/failure")
    public String paymentFailure(Model model) {
        return "payment/failure";
    }
}
