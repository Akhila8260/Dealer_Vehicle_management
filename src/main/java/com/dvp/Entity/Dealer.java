package com.dvp.Entity;

import com.dvp.Enums.SubscriptionType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name = "dealer")
public class Dealer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@NotBlank(message = "dealer name cannot be empty")
	@Size(min = 3,max = 50,message = "Dealer name must be between 3 and 50 characters ")
	private String name;
	@NotBlank(message = "email cannot be empty")
	@Email(message = "Invalid email format")
	@Column(unique = true, nullable = false)
	private String email;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private SubscriptionType subscriptionType= SubscriptionType.BASIC;

}
