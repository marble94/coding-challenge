package de.marble94.shopping_basket.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PriceCalculatorTest {

    private final PriceCalculator noDeals = new PriceCalculator(Fixtures.INVENTORY, List.of());

    @Test
    void emptyItemsCostNothing() {
        assertThat(noDeals.total(Map.of())).isEqualTo(Money.ZERO);
    }

    @Test
    void withoutDealsTotalIsSubtotal() {
        assertThat(noDeals.total(Map.of("A0001", 1, "A0002", 2))).isEqualTo(Money.euro("20.97"));
    }

    @Test
    void appliesDealOnlyToItsProduct() {
        var calculator = new PriceCalculator(Fixtures.INVENTORY, List.of(DealRule.buyOneGetOneFree("A0002")));
        assertThat(calculator.total(Map.of("A0001", 2))).isEqualTo(Money.euro("25.98"));
    }

    @Test
    void rejectsDealForUnknownProduct() {
        assertThatThrownBy(() -> new PriceCalculator(Fixtures.INVENTORY, List.of(DealRule.buyOneGetOneFree("X999"))))
                .isInstanceOf(UnknownProductException.class);
    }

    @Test
    void rejectsTwoDealsForOneProduct() {
        var deals = List.of(DealRule.buyOneGetOneFree("A0001"), DealRule.percentOff("A0001", 10));
        assertThatThrownBy(() -> new PriceCalculator(Fixtures.INVENTORY, deals))
                .isInstanceOf(IllegalStateException.class);
    }
}
