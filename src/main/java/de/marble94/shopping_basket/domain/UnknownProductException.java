package de.marble94.shopping_basket.domain;

/**
 * Thrown when a product code is not in the {@link Inventory}, for example when scanning an unknown code.
 */
public class UnknownProductException extends RuntimeException {
    public UnknownProductException(String code) {
        super("Unknown product: " + code);
    }
}
