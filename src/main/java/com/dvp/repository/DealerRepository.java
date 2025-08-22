package com.dvp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dvp.Entity.Dealer;

public interface DealerRepository extends JpaRepository<Dealer, Long> {
	

}
