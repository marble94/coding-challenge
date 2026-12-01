package de.marble94.shopping_basket.application;

import java.util.UUID;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(UUID id) {
        super("Unknown user: " + id);
    }
}
