package com.dvp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dvp.Entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
