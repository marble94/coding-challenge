package de.marble94.shopping_basket.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BasketTest {

    private final Basket basket = new Basket(Fixtures.INVENTORY, new PriceCalculator(Fixtures.INVENTORY, List.of()));

    @Test
    void newBasketIsEmpty() {
        assertThat(basket.items()).isEmpty();
        assertThat(basket.total()).isEqualTo(Money.ZERO);
    }

    @Test
    void scanningIncreasesQuantity() {
        basket.scan("A0001");
        basket.scan("A0001");
        assertThat(basket.items()).containsEntry("A0001", 2);
        assertThat(basket.total()).isEqualTo(Money.euro("25.98"));
    }

    @Test
    void unknownCodeIsRejectedAndBasketUnchanged() {
        assertThatThrownBy(() -> basket.scan("X999")).isInstanceOf(UnknownProductException.class);
        assertThat(basket.items()).isEmpty();
    }

    @Test
    void clearEmptiesBasket() {
        basket.scan("A0001");
        basket.clear();
        assertThat(basket.items()).isEmpty();
    }

    @Test
    @DisplayName("Buy1Get1Free A0002: A0002, A0001, A0002 => 16.98")
    void buyOneGetOneFree() {
        var basket = basketWith(DealRule.buyOneGetOneFree("A0002"));
        basket.scan("A0002");
        basket.scan("A0001");
        basket.scan("A0002");
        assertThat(basket.total()).isEqualTo(Money.euro("16.98"));
    }

    @Test
    @DisplayName("10Percent A0001: A0002, A0001, A0002 => 19.67")
    void tenPercentOff() {
        var basket = basketWith(DealRule.percentOff("A0001", 10));
        basket.scan("A0002");
        basket.scan("A0001");
        basket.scan("A0002");
        assertThat(basket.total()).isEqualTo(Money.euro("19.67"));
    }

    private static Basket basketWith(DealRule... deals) {
        return new Basket(Fixtures.INVENTORY, new PriceCalculator(Fixtures.INVENTORY, List.of(deals)));
    }
}
