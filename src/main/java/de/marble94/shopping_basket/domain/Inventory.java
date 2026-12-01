package de.marble94.shopping_basket.domain;

import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * The warehouse: all products that can be scanned, looked up by their code.
 *
 * <p>Immutable once created. Unknown codes fail fast with {@link UnknownProductException}.
 */
public final class Inventory {

    private final Map<String, Product> products;

    /**
     * Creates an inventory from the given products.
     *
     * @throws IllegalStateException if two products share the same code
     */
    public Inventory(Collection<Product> products) {
        this.products = products.stream().collect(Collectors.toUnmodifiableMap(Product::code, Function.identity()));
    }

    /**
     * Returns the product with the given code.
     *
     * @throws UnknownProductException if no product has this code
     */
    public Product find(String code) {
        Product product = products.get(code);
        if (product == null) {
            throw new UnknownProductException(code);
        }
        return product;
    }

    /** Returns all products, in no particular order. */
    public Collection<Product> products() {
        return products.values();
    }
}
