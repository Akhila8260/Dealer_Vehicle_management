package com.dvp.services;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.stereotype.Service;

import com.dvp.Entity.Dealer;
import com.dvp.Entity.Payment;
import com.dvp.Enums.PaymentMethod;
import com.dvp.Enums.PaymentStatus;
import com.dvp.repository.DealerRepository;
import com.dvp.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepo;

    @Autowired
    private DealerRepository dealerRepo;

    @Autowired
    private TaskScheduler scheduler;

    public Payment initiate(Long dealerId, double amount, PaymentMethod method) {
        // Validate dealer
        Dealer dealer = dealerRepo.findById(dealerId)
                .orElseThrow(() -> new RuntimeException("Dealer not found with id " + dealerId));

        // Create payment
        Payment payment = Payment.builder()
                .dealer(dealer)
                .amount(amount)
                .method(method)
                .status(PaymentStatus.PENDING)
                .createdAt(Instant.now())
                .updateAt(Instant.now())
                .build();

        // Save payment
        Payment saved = paymentRepo.save(payment);

        // Schedule task to mark payment as SUCCESS after 5 seconds
        scheduler.schedule(() -> markSuccess(saved.getId()), Instant.now().plusSeconds(5));

        return saved;
    }

    private void markSuccess(Long paymentId) {
        paymentRepo.findById(paymentId).ifPresent(payment -> {
            payment.setStatus(PaymentStatus.SUCCESS);
            payment.setUpdateAt(Instant.now());
            paymentRepo.save(payment);
        });
    }

    public Payment get(Long id) {
        return paymentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id " + id));
    }
}
