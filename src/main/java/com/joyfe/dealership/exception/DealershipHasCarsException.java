package com.joyfe.dealership.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DealershipHasCarsException extends DealershipException {

    public DealershipHasCarsException(Long id) {
        super("No se puede borrar el concesionario " + id + " porque tiene coches");
    }
}
