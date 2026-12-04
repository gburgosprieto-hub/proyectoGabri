package com.joyfe.dealership.model;

public record Car(Long id, Long dealershipId, String brand, String model, double price,
                  FuelType fuelType) {
}
