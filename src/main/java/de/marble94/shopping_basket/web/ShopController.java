package de.marble94.shopping_basket.web;

import de.marble94.shopping_basket.domain.Inventory;
import de.marble94.shopping_basket.domain.PriceCalculator;
import de.marble94.shopping_basket.web.dto.DealResponse;
import de.marble94.shopping_basket.web.dto.ProductResponse;
import java.util.Comparator;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShopController {

    private final Inventory inventory;
    private final PriceCalculator calculator;

    public ShopController(Inventory inventory, PriceCalculator calculator) {
        this.inventory = inventory;
        this.calculator = calculator;
    }

    @GetMapping("/inventory")
    public List<ProductResponse> inventory() {
        return inventory.products().stream()
                .map(product ->
                        new ProductResponse(product.code(), product.price().amount()))
                .sorted(Comparator.comparing(ProductResponse::code))
                .toList();
    }

    @GetMapping("/deals")
    public List<DealResponse> deals() {
        return calculator.deals().stream().map(DealResponse::of).toList();
    }
}
