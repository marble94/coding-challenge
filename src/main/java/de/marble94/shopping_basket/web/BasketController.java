package de.marble94.shopping_basket.web;

import de.marble94.shopping_basket.application.UserService;
import de.marble94.shopping_basket.web.dto.BasketResponse;
import de.marble94.shopping_basket.web.dto.ScanRequest;
import de.marble94.shopping_basket.web.dto.TotalResponse;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/{userId}/basket")
public class BasketController {

    private final UserService users;

    public BasketController(UserService users) {
        this.users = users;
    }

    @PostMapping("/items")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void scan(@PathVariable UUID userId, @Valid @RequestBody ScanRequest request) {
        users.basketOf(userId).scan(request.code());
    }

    @GetMapping
    public BasketResponse basket(@PathVariable UUID userId) {
        var basket = users.basketOf(userId);
        return new BasketResponse(basket.items(), TotalResponse.of(basket.total()));
    }

    @GetMapping("/total")
    public TotalResponse total(@PathVariable UUID userId) {
        return TotalResponse.of(users.basketOf(userId).total());
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void clear(@PathVariable UUID userId) {
        users.basketOf(userId).clear();
    }
}
