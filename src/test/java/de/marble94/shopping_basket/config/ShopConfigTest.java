package de.marble94.shopping_basket.config;

import static org.assertj.core.api.Assertions.assertThat;

import de.marble94.shopping_basket.domain.PriceCalculator;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

class ShopConfigTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withUserConfiguration(ShopConfig.class)
            .withPropertyValues("shop.inventory[A0001]=12.99", "shop.inventory[A0002]=3.99");

    @Test
    void createsBeansFromValidConfig() {
        runner.withPropertyValues("shop.deals[0].product=A0002", "shop.deals[0].type=BUY_ONE_GET_ONE_FREE")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context.getBean(PriceCalculator.class).deals()).hasSize(1);
                });
    }

    @Test
    void failsForDealOnUnknownProduct() {
        runner.withPropertyValues("shop.deals[0].product=X999", "shop.deals[0].type=BUY_ONE_GET_ONE_FREE")
                .run(context -> assertThat(context).hasFailed());
    }

    @Test
    void failsForPercentOffWithoutPercent() {
        runner.withPropertyValues("shop.deals[0].product=A0001", "shop.deals[0].type=PERCENT_OFF")
                .run(context -> assertThat(context).hasFailed());
    }

    @Test
    void failsForNonPositivePrice() {
        runner.withPropertyValues("shop.inventory[A0003]=0")
                .run(context -> assertThat(context).hasFailed());
    }
}
