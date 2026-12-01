package de.marble94.shopping_basket.domain;

/**
 * A product from the inventory, identified by its code.
 *
 * @param code unique product code, e.g. {@code "A0001"}
 * @param price unit price as {@link Money}.
 */
public record Product(String code, Money price) {

    /**
     * Validates the product's domain rules.
     *
     * @throws IllegalArgumentException if {@code code} is blank or {@code price} is zero
     */
    public Product {
        if (code.isBlank()) {
            throw new IllegalArgumentException("Product code must not be blank");
        }
        if (price.equals(Money.ZERO)) {
            throw new IllegalArgumentException("Price must be positive: " + code);
        }
    }
}
