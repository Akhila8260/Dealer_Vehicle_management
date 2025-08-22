package com.dvp.Dto;

import com.dvp.Entity.Vehicle;
import com.dvp.Enums.VehicleStatus;

public record VehicleDto(Long id, String model, Double price, VehicleStatus status, String dealerName) {

    public static VehicleDto from(Vehicle vehicle) {
        return new VehicleDto(
            vehicle.getId(),
            vehicle.getModel(),
            vehicle.getPrice(),
            vehicle.getStatus(),
            vehicle.getDealer().getName() // Access dealer name only
        );
    }
}
