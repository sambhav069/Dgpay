package com.example.Payment.repositroy;

import com.example.Payment.model.PaymentData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentData , Long> {

    Optional<PaymentData> findByOrderId(String orderId);
    Optional<PaymentData> findBypaymentReferenceId (String paymentRefrenceId);
}
