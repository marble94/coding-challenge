package de.marble94.shopping_basket.domain;

/**
 * A sales deal for one product, e.g. "Buy 1 Get 1 Free on A0002" or "10% off A0001".
 *
 * <p>Create rules with {@link #buyOneGetOneFree(String)} or {@link #percentOff(String, int)}.
 *
 * @param productCode the code of the product
 * @param type to determine how the discount is calculated
 * @param percent to calculate the discount in percent for {@link DealType#PERCENT_OFF}, otherwise ignored
 */
public record DealRule(String productCode, DealType type, int percent) {

    /**
     * Validates the deal.
     *
     * @throws IllegalArgumentException if {@code productCode} is blank, or {@code percent} is
     *     outside 1-100 for a {@link DealType#PERCENT_OFF} deal
     */
    public DealRule {
        if (productCode.isBlank()) {
            throw new IllegalArgumentException("Deal product code must not be blank");
        }
        if (type == DealType.PERCENT_OFF && (percent < 1 || percent > 100)) {
            throw new IllegalArgumentException("Percent must be 1-100 for " + productCode + ", was " + percent);
        }
    }

    public static DealRule buyOneGetOneFree(String productCode) {
        return new DealRule(productCode, DealType.BUY_ONE_GET_ONE_FREE, 0);
    }

    public static DealRule percentOff(String productCode, int percent) {
        return new DealRule(productCode, DealType.PERCENT_OFF, percent);
    }

    Money discount(Product product, int quantity) {
        return type.discount(product.price(), quantity, this);
    }
}
