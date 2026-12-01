package de.marble94.shopping_basket.config;

import de.marble94.shopping_basket.domain.DealType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties("shop")
public record ShopProperties(
        @NotEmpty Map<String, @Positive BigDecimal> inventory,
        @DefaultValue @Valid List<Deal> deals) {

    public record Deal(@NotBlank String product, @NotNull DealType type, Integer percent) {}
}
