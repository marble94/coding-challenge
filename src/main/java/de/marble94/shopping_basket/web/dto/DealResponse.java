package de.marble94.shopping_basket.web.dto;

import de.marble94.shopping_basket.domain.DealRule;
import de.marble94.shopping_basket.domain.DealType;

public record DealResponse(String product, DealType type, int percent) {
    public static DealResponse of(DealRule rule) {
        return new DealResponse(rule.productCode(), rule.type(), rule.percent());
    }
}
