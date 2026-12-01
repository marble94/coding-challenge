package de.marble94.shopping_basket.domain;

/**
 * The type of supported deals with the respective discount calculation.
 */
public enum DealType {
    BUY_ONE_GET_ONE_FREE {
        @Override
        Money discount(Money price, int quantity, DealRule rule) {
            return price.times(quantity / 2);
        }
    },
    PERCENT_OFF {
        @Override
        Money discount(Money price, int quantity, DealRule rule) {
            return price.times(quantity).percent(rule.percent());
        }
    };

    abstract Money discount(Money price, int quantity, DealRule rule);
}
