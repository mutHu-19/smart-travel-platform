package com.smart.travel.paymentservice.repository;

import com.smart.travel.paymentservice.entity.Payment;
import com.smart.travel.paymentservice.entity.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
    List<Payment> findByUserId(Long userId);
    
    List<Payment> findByBookingId(Long bookingId);
    
    Optional<Payment> findByTransactionId(String transactionId);
    
    List<Payment> findByStatus(PaymentStatus status);  
    
    boolean existsByBookingIdAndStatus(Long bookingId, PaymentStatus status);  
}