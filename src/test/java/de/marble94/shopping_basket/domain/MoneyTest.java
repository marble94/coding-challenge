package de.marble94.shopping_basket.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

public class MoneyTest {
    @Test
    public void initializes() {
        assertThat(Money.euro("0")).isEqualTo(Money.ZERO);
        assertThat(new Money(BigDecimal.ZERO)).isEqualTo(Money.ZERO);
        assertThatThrownBy(() -> Money.euro("-1.00")).isInstanceOf(IllegalArgumentException.class);
        assertThat(Money.euro("3.9")).isEqualTo(Money.euro("3.90"));
    }

    @Test
    void addsAndSubtracts() {
        assertThat(Money.ZERO.plus(Money.euro("3.99"))).isEqualTo(Money.euro("3.99"));
        assertThat(Money.euro("20.97").minus(Money.euro("1.30"))).isEqualTo(Money.euro("19.67"));
    }

    @Test
    void multipliesByQuantity() {
        assertThat(Money.euro("12.99").times(2)).isEqualTo(Money.euro("25.98"));
    }

    @Test
    void roundsPercentageHalfUp() {
        assertThat(Money.euro("12.99").percent(10)).isEqualTo(Money.euro("1.30"));
    }
}
