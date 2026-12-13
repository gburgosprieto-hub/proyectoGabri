package com.joyfe.dealership.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidDealershipStatusException extends DealershipException {

    public InvalidDealershipStatusException() {
        super("El estado del concesionario es obligatorio");
    }
}