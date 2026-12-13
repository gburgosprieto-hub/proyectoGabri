package com.joyfe.dealership.service;

import com.joyfe.dealership.dto.DealershipStatsResponse;
import com.joyfe.dealership.model.Car;
import com.joyfe.dealership.model.FuelType;
import com.joyfe.dealership.dto.DealershipStatusChange;
import com.joyfe.dealership.exception.InvalidDealershipStatusException;
import com.joyfe.dealership.dto.DealershipRequest;
import com.joyfe.dealership.dto.DealershipResponse;
import com.joyfe.dealership.dto.CarResponse;
import com.joyfe.dealership.exception.DealershipAlreadyExistsException;
import com.joyfe.dealership.exception.DealershipHasCarsException;
import com.joyfe.dealership.exception.DealershipNotFoundException;
import com.joyfe.dealership.mapper.CarMapper;
import com.joyfe.dealership.mapper.DealershipMapper;
import com.joyfe.dealership.model.Dealership;
import com.joyfe.dealership.repository.CarRepository;
import com.joyfe.dealership.repository.DealershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealershipService {

    private final DealershipRepository dealershipRepository;
    private final CarRepository carRepository;
    private final DealershipMapper dealershipMapper;
    private final CarMapper carMapper;

    public DealershipService(DealershipRepository dealershipRepository, CarRepository carRepository,
                             DealershipMapper dealershipMapper, CarMapper carMapper) {
        this.dealershipRepository = dealershipRepository;
        this.carRepository = carRepository;
        this.dealershipMapper = dealershipMapper;
        this.carMapper = carMapper;
    }

    public List<DealershipResponse> findAll() {
        return dealershipRepository.findAll().stream()
                .map(dealershipMapper::toResponse)
                .toList();
    }

    public DealershipResponse findById(Long id) {
        return dealershipMapper.toResponse(getDealership(id));
    }

    public List<CarResponse> carsOf(Long id) {
        Dealership dealership = getDealership(id);
        return carRepository.findByDealershipId(id).stream()
                .map(car -> carMapper.toResponse(car, dealership.name()))
                .toList();
    }

    public DealershipResponse create(DealershipRequest request) {
        dealershipRepository.findByName(request.name())
                .ifPresent(existing -> { throw new DealershipAlreadyExistsException(request.name()); });
        Dealership dealership = dealershipMapper.toEntity(dealershipRepository.nextId(), request);
        return dealershipMapper.toResponse(dealershipRepository.save(dealership));
    }

    public DealershipResponse replace(Long id, DealershipRequest request) {
        getDealership(id);
        dealershipRepository.findByName(request.name())
                .filter(existing -> !existing.id().equals(id))
                .ifPresent(existing -> { throw new DealershipAlreadyExistsException(request.name()); });
        Dealership dealership = dealershipMapper.toEntity(id, request);
        return dealershipMapper.toResponse(dealershipRepository.save(dealership));
    }

    public DealershipResponse changeStatus(Long id, DealershipStatusChange change) {
        Dealership dealership = getDealership(id);

        if (change.active() == null) {
            throw new InvalidDealershipStatusException();
        }

        Dealership updated = new Dealership(
                dealership.id(),
                dealership.name(),
                dealership.city(),
                dealership.foundedYear(),
                dealership.type(),
                change.active()
        );

        return dealershipMapper.toResponse(dealershipRepository.save(updated));
    }

    public DealershipStatsResponse stats(Long id) {
        Dealership dealership = getDealership(id);

        List<Car> cars = carRepository.findByDealershipId(id);

        long totalCars = cars.stream().count();

        long petrolCars = cars.stream()
                .filter(car -> car.fuelType() == FuelType.PETROL)
                .count();

        long dieselCars = cars.stream()
                .filter(car -> car.fuelType() == FuelType.DIESEL)
                .count();

        long hybridCars = cars.stream()
                .filter(car -> car.fuelType() == FuelType.HYBRID)
                .count();

        long electricCars = cars.stream()
                .filter(car -> car.fuelType() == FuelType.ELECTRIC)
                .count();

        return new DealershipStatsResponse(
                dealership.id(),
                dealership.name(),
                totalCars,
                petrolCars,
                dieselCars,
                hybridCars,
                electricCars
        );
    }

    public void delete(Long id) {
        getDealership(id);
        if (!carRepository.findByDealershipId(id).isEmpty()) {
            throw new DealershipHasCarsException(id);
        }
        dealershipRepository.deleteById(id);
    }

    private Dealership getDealership(Long id) {
        return dealershipRepository.findById(id)
                .orElseThrow(() -> new DealershipNotFoundException(id));
    }
}
