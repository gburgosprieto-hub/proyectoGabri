package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.FuelType;

public record CarRequest(Long dealershipId, String brand, String model, double price,
                         FuelType fuelType) {
}
