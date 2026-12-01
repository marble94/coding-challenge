package de.marble94.shopping_basket.domain;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Calculates basket totals: the sum of {@code price * quantity} per product, minus the discount
 * of that product's deal, if it has one.
 *
 * <p>Discounts are rounded to cents per product line, not once on the total. Each product has at
 * most one deal.</p>
 */
public final class PriceCalculator {

    private final Inventory inventory;
    private final Map<String, DealRule> deals;

    /**
     * Creates a calculator for the given inventory and deals.
     *
     * @throws UnknownProductException if a deal refers to a product that is not in the inventory
     * @throws IllegalStateException if two deals refer to the same product
     */
    public PriceCalculator(Inventory inventory, List<DealRule> deals) {
        this.inventory = inventory;
        deals.forEach(deal -> inventory.find(deal.productCode()));
        this.deals = deals.stream()
                .collect(Collectors.toUnmodifiableMap(DealRule::productCode, Function.identity(), (first, _) -> {
                    throw new IllegalStateException("Only one deal per product allowed: " + first.productCode());
                }));
    }

    /**
     * Returns the total price of the given items with all deals applied.
     *
     * @param items quantity per product code, e.g. {@code {"A0002": 2, "A0001": 1}}
     * @throws UnknownProductException if an item's code is not in the inventory
     */
    public Money total(Map<String, Integer> items) {
        return items.entrySet().stream()
                .map(item -> lineTotal(item.getKey(), item.getValue()))
                .reduce(Money.ZERO, Money::plus);
    }

    public List<DealRule> deals() {
        return List.copyOf(deals.values());
    }

    private Money lineTotal(String code, int quantity) {
        Product product = inventory.find(code);
        Money subtotal = product.price().times(quantity);
        DealRule deal = deals.get(code);
        return deal == null ? subtotal : subtotal.minus(deal.discount(product, quantity));
    }
}
