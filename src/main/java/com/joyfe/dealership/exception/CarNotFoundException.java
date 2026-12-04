package com.joyfe.dealership.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CarNotFoundException extends DealershipException {

    public CarNotFoundException(Long id) {
        super("No existe el coche con id " + id);
    }
}
