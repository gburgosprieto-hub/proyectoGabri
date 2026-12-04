package com.joyfe.dealership.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidCarPriceException extends DealershipException {

    public InvalidCarPriceException(double price) {
        super("El precio debe ser mayor que cero: " + price);
    }
}
