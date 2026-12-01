package de.marble94.shopping_basket.web.dto;

import de.marble94.shopping_basket.domain.Money;
import java.math.BigDecimal;

public record TotalResponse(BigDecimal total, String currency) {
    public static TotalResponse of(Money money) {
        return new TotalResponse(money.amount(), "EUR");
    }
}
