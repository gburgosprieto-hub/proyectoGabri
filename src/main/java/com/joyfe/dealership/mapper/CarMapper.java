package com.joyfe.dealership.mapper;

import com.joyfe.dealership.dto.CarRequest;
import com.joyfe.dealership.dto.CarResponse;
import com.joyfe.dealership.model.Car;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {

    public Car toEntity(Long id, CarRequest request) {
        return new Car(id, request.dealershipId(), request.brand(), request.model(),
                request.price(), request.fuelType());
    }

    public CarResponse toResponse(Car car, String dealershipName) {
        return new CarResponse(car.id(), car.dealershipId(), dealershipName, car.brand(),
                car.model(), car.price(), car.fuelType());
    }
}
