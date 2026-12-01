package de.marble94.shopping_basket.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * A non-negative amount of money in euros, always stored with two decimal places.
 *
 * <p>Amounts are rounded {@link java.math.RoundingMode#HALF_UP half-up} to cents on creation,
 * so equal values are always equal records ({@code 3.9} equals {@code 3.90}).
 *
 * @param amount the amount in euros
 */
public record Money(BigDecimal amount) {
    public static final Money ZERO = new Money(BigDecimal.ZERO);

    /**
     * Validates and normalizes the amount.
     *
     * <ul>
     *   <li>Negative amounts are rejected: prices, subtotals, discounts and totals are never below zero.</li>
     *   <li>The amount is rounded to cents (scale 2) using {@link RoundingMode#HALF_UP}, e.g. 1.299 becomes 1.30.</li>
     * </ul>
     *
     * @throws IllegalArgumentException if {@code amount} is negative
     */
    public Money {
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Amount must not be negative: " + amount);
        }
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Initializes the object with a string decimal number.
     *
     * @param amount to set
     */
    public static Money euro(String amount) {
        return new Money(new BigDecimal(amount));
    }

    /**
     * Adds money to the existing amount.
     * @param other object
     * @return result
     */
    public Money plus(Money other) {
        return new Money(amount.add(other.amount));
    }

    /**
     * Subtract money from the existing amount.
     * @param other object
     * @return result
     */
    public Money minus(Money other) {
        return new Money(amount.subtract(other.amount));
    }

    /**
     * Multiply money with the quantity.
     * @param quantity to use
     * @return result
     */
    public Money times(int quantity) {
        return new Money(amount.multiply(BigDecimal.valueOf(quantity)));
    }

    /**
     * Determine percent of current amount.
     * @param percent percentage to use
     * @return result
     */
    public Money percent(int percent) {
        return new Money(
                amount.multiply(BigDecimal.valueOf(percent)).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP));
    }
}
