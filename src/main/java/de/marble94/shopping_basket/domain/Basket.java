package de.marble94.shopping_basket.domain;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Threadsafe shopping basket of a user.
 *
 * <p>The basket owns its contents, pricing is delegated to {@link PriceCalculator}.</p>
 */
public final class Basket {

    private final Inventory inventory;
    private final PriceCalculator calculator;
    private final Map<String, Integer> items = new LinkedHashMap<>();

    public Basket(Inventory inventory, PriceCalculator calculator) {
        this.inventory = inventory;
        this.calculator = calculator;
    }

    public synchronized void scan(String code) {
        inventory.find(code);
        items.merge(code, 1, Integer::sum);
    }

    public synchronized Money total() {
        return calculator.total(items);
    }

    public synchronized Map<String, Integer> items() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(items)); // snapshot in scan order
    }

    public synchronized void clear() {
        items.clear();
    }
}
