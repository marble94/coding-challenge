package de.marble94.shopping_basket.config;

import de.marble94.shopping_basket.domain.DealRule;
import de.marble94.shopping_basket.domain.Inventory;
import de.marble94.shopping_basket.domain.Money;
import de.marble94.shopping_basket.domain.PriceCalculator;
import de.marble94.shopping_basket.domain.Product;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(ShopProperties.class)
class ShopConfig {

    @Bean
    Inventory inventory(ShopProperties properties) {
        return new Inventory(properties.inventory().entrySet().stream()
                .map(entry -> new Product(entry.getKey(), new Money(entry.getValue())))
                .toList());
    }

    @Bean
    PriceCalculator priceCalculator(Inventory inventory, ShopProperties properties) {
        return new PriceCalculator(
                inventory, properties.deals().stream().map(ShopConfig::toRule).toList());
    }

    private static DealRule toRule(ShopProperties.Deal deal) {
        return switch (deal.type()) {
            case BUY_ONE_GET_ONE_FREE -> DealRule.buyOneGetOneFree(deal.product());
            case PERCENT_OFF -> DealRule.percentOff(deal.product(), deal.percent() == null ? 0 : deal.percent());
        };
    }
}
