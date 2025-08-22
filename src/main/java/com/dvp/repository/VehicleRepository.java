package com.dvp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dvp.Entity.Vehicle;
import com.dvp.Enums.SubscriptionType;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
	@Query("select v from Vehicle v where v.dealer.subscriptionType =:subType")
	List<Vehicle> findAllByDealersSubscription(@Param("subType")SubscriptionType subtType);

}
