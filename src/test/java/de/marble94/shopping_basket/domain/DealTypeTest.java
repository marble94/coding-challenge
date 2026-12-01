package de.marble94.shopping_basket.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class DealTypeTest {

    @ParameterizedTest(name = "{0} x A0002 -> {1} off")
    @CsvSource({"0, 0.00", "1, 0.00", "2, 3.99", "3, 3.99", "4, 7.98", "5, 7.98"})
    void buyOneGetOneFreeMakesEverySecondItemFree(int quantity, String expectedDiscount) {
        var deal = DealRule.buyOneGetOneFree("A0002");
        assertThat(deal.discount(Fixtures.A0002, quantity)).isEqualTo(Money.euro(expectedDiscount));
    }

    @Test
    void percentOffRoundsHalfUp() {
        var deal = DealRule.percentOff("A0001", 10);
        assertThat(deal.discount(Fixtures.A0001, 1)).isEqualTo(Money.euro("1.30"));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 101})
    void rejectsInvalidPercent(int percent) {
        assertThatThrownBy(() -> DealRule.percentOff("A0001", percent)).isInstanceOf(IllegalArgumentException.class);
    }
}
