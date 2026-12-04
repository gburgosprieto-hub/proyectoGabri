package com.joyfe.dealership.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class DealershipNotFoundException extends DealershipException {

    public DealershipNotFoundException(Long id) {
        super("No existe el concesionario con id " + id);
    }
}
