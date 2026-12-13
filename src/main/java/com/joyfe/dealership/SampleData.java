
package com.joyfe.dealership;

import com.joyfe.dealership.model.Car;
import com.joyfe.dealership.model.Dealership;
import com.joyfe.dealership.model.DealershipType;
import com.joyfe.dealership.model.FuelType;
import com.joyfe.dealership.repository.CarRepository;
import com.joyfe.dealership.repository.DealershipRepository;

public final class SampleData {

    private SampleData() {
    }

    public static void load(DealershipRepository dealerships, CarRepository cars) {

        dealerships.save(new Dealership(dealerships.nextId(), "Ferrari Madrid", "Madrid", 1995, DealershipType.OFFICIAL, true));
        dealerships.save(new Dealership(dealerships.nextId(), "Porsche Barcelona", "Barcelona", 2001, DealershipType.OFFICIAL, true));
        dealerships.save(new Dealership(dealerships.nextId(), "Luxury Motors", "Valencia", 2010, DealershipType.MULTIBRAND, true));
        dealerships.save(new Dealership(dealerships.nextId(), "Classic Cars", "Sevilla", 2005, DealershipType.USED, true));
        dealerships.save(new Dealership(dealerships.nextId(), "Motor Sport", "Malaga", 2020, DealershipType.MULTIBRAND, false));

        cars.save(new Car(cars.nextId(), 1L, "Ferrari", "488 GTB", 220000, FuelType.PETROL));
        cars.save(new Car(cars.nextId(), 1L, "Ferrari", "SF90 Stradale", 450000, FuelType.HYBRID));
        cars.save(new Car(cars.nextId(), 2L, "Porsche", "911 GT3 RS", 250000, FuelType.PETROL));
        cars.save(new Car(cars.nextId(), 2L, "Porsche", "Taycan", 110000, FuelType.ELECTRIC));
        cars.save(new Car(cars.nextId(), 3L, "Lamborghini", "Huracan", 210000, FuelType.PETROL));
        cars.save(new Car(cars.nextId(), 3L, "Audi", "RS6", 130000, FuelType.PETROL));
        cars.save(new Car(cars.nextId(), 4L, "BMW", "320d", 25000, FuelType.DIESEL));
        cars.save(new Car(cars.nextId(), 4L, "Mercedes", "C220", 28000, FuelType.DIESEL));
    }
}
