package com.joyfe.dealership.service;

import com.joyfe.dealership.dto.CarRequest;
import com.joyfe.dealership.dto.CarResponse;
import com.joyfe.dealership.exception.CarNotFoundException;
import com.joyfe.dealership.exception.DealershipNotFoundException;
import com.joyfe.dealership.exception.InvalidCarPriceException;
import com.joyfe.dealership.mapper.CarMapper;
import com.joyfe.dealership.model.Car;
import com.joyfe.dealership.model.Dealership;
import com.joyfe.dealership.model.FuelType;
import com.joyfe.dealership.repository.CarRepository;
import com.joyfe.dealership.repository.DealershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {

    private final CarRepository carRepository;
    private final DealershipRepository dealershipRepository;
    private final CarMapper carMapper;

    public CarService(CarRepository carRepository, DealershipRepository dealershipRepository,
                      CarMapper carMapper) {
        this.carRepository = carRepository;
        this.dealershipRepository = dealershipRepository;
        this.carMapper = carMapper;
    }

    public List<CarResponse> findAll(FuelType fuelType, Long dealershipId) {
    return carRepository.findAll().stream()
            .filter(car -> fuelType == null || car.fuelType() == fuelType)
            .filter(car -> dealershipId == null || car.dealershipId().equals(dealershipId))
            .map(this::toResponse)
            .toList();
    }

    public CarResponse findById(Long id) {
        return toResponse(getCar(id));
    }

    public CarResponse create(CarRequest request) {
        Dealership dealership = getDealership(request.dealershipId());
        if (request.price() <= 0) {
            throw new InvalidCarPriceException(request.price());
        }
        Car car = carMapper.toEntity(carRepository.nextId(), request);
        return carMapper.toResponse(carRepository.save(car), dealership.name());
    }

    public CarResponse replace(Long id, CarRequest request) {
        getCar(id);

        Dealership dealership = getDealership(request.dealershipId());

        if (request.price() <= 0) {
            throw new InvalidCarPriceException(request.price());
        }

        Car car = carMapper.toEntity(id, request);

        return carMapper.toResponse(carRepository.save(car), dealership.name());
    }

    public void delete(Long id) {
        getCar(id);
        carRepository.deleteById(id);
    }

    private Car getCar(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new CarNotFoundException(id));
    }

    private Dealership getDealership(Long id) {
        return dealershipRepository.findById(id)
                .orElseThrow(() -> new DealershipNotFoundException(id));
    }

    private CarResponse toResponse(Car car) {
        return carMapper.toResponse(car, getDealership(car.dealershipId()).name());
    }
}
