package com.dvp.Dto;

import com.dvp.Enums.PaymentMethod;

import jakarta.validation.constraints.NotNull;

public record PaymentInitiateRequest(
		@NotNull Long dealerId,
		@NotNull Double amount,
		@NotNull PaymentMethod method
		) {

}
