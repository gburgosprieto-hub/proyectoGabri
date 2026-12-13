package com.joyfe.dealership.dto;

public record DealershipStatsResponse(
        Long dealershipId,
        String dealershipName,
        long totalCars,
        long petrolCars,
        long dieselCars,
        long hybridCars,
        long electricCars
) {
}