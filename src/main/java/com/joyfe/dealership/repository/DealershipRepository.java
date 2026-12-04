package com.joyfe.dealership.repository;

import com.joyfe.dealership.model.Dealership;

import java.util.Optional;

public interface DealershipRepository extends Repository<Dealership, Long> {

    Long nextId();

    Optional<Dealership> findByName(String name);
}
