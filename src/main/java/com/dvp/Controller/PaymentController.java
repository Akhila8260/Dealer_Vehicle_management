package com.dvp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.dvp.Dto.PaymentDto;
import com.dvp.Dto.PaymentInitiateRequest;
import com.dvp.Entity.Payment;
import com.dvp.services.PaymentService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/payment")
public class PaymentController {
	@Autowired
	private PaymentService service;
	@PostMapping("/initiate")
	@ResponseStatus(HttpStatus.CREATED)
	public Payment initiate(@Valid @RequestBody PaymentInitiateRequest request) {
		return service.initiate(request.dealerId(), request.amount(), request.method());
	}
	@GetMapping("/{id}")
	public PaymentDto getpayment(@PathVariable Long id) {
		return PaymentDto.from(service.get(id));
	}

}
