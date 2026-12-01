package de.marble94.shopping_basket.domain;

import java.util.List;

public final class Fixtures {

    public static final Product A0001 = new Product("A0001", Money.euro("12.99"));
    public static final Product A0002 = new Product("A0002", Money.euro("3.99"));
    public static final Inventory INVENTORY = new Inventory(List.of(A0001, A0002));

    private Fixtures() {}
}
