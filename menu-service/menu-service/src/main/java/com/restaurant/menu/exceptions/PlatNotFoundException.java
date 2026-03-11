package com.restaurant.menu.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class PlatNotFoundException extends RuntimeException {
    public PlatNotFoundException(Long id) {
        super("Plat non trouvé avec l'ID: " + id);
    }

    public PlatNotFoundException(String message) {
        super(message);
    }
}