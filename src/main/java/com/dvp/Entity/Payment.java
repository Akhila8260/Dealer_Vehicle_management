package com.dvp.Entity;

import java.time.Instant;

import com.dvp.Enums.PaymentMethod;
import com.dvp.Enums.PaymentStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "payment")
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name="dealer_id")
	private Dealer dealer;
	@Min(1)
	@Column(nullable = false)
	private double amount;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PaymentMethod method;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PaymentStatus status;
	
	@Column(nullable = false, updatable = false)
	private Instant createdAt;
	
	private Instant updateAt;

}
