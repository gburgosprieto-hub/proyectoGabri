package com.joyfe.dealership.dto;

import com.joyfe.dealership.model.FuelType;

public record CarResponse(Long id, Long dealershipId, String dealershipName, String brand,
                          String model, double price, FuelType fuelType) {
}
