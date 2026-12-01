package de.marble94.shopping_basket.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

public class InventoryTest {

    @Test
    void findsKnownProduct() {
        assertThat(Fixtures.INVENTORY.find("A0001").price()).isEqualTo(Money.euro("12.99"));
    }

    @Test
    void rejectsUnknownCode() {
        assertThatThrownBy(() -> Fixtures.INVENTORY.find("X999"))
                .isInstanceOf(UnknownProductException.class)
                .hasMessage("Unknown product: X999");
    }

    @Test
    void rejectsInvalidProducts() {
        assertThatThrownBy(() -> new Product(" ", Money.euro("1.00"))).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Product("A0003", Money.ZERO)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsDuplicateCodes() {
        assertThatThrownBy(() -> new Inventory(List.of(Fixtures.A0001, Fixtures.A0001)))
                .isInstanceOf(IllegalStateException.class);
    }
}
