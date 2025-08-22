package com.dvp.Dto;

import com.dvp.Entity.Dealer;
import com.dvp.Enums.SubscriptionType;

public record Dealerdto(Long id, String name, String email, SubscriptionType subscriptionType) {

    public static Dealerdto from(Dealer dealer) {
        return new Dealerdto(
            dealer.getId(),
            dealer.getName(),
            dealer.getEmail(),
            dealer.getSubscriptionType()
        );
    }
}


