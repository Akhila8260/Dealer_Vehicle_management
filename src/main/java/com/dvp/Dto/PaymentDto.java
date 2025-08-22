package com.dvp.Dto;

import com.dvp.Entity.Payment;

public record PaymentDto(Long id, Double amount, String method, String dealerName) {
    public static PaymentDto from(Payment p) {
        return new PaymentDto(
        		p.getId(),
                p.getAmount(),
                p.getMethod().toString(), // ensure it’s String
                p.getDealer() != null ? p.getDealer().getName() : null // avoid null pointer
        );
    }
}

