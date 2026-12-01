package de.marble94.shopping_basket.application;

import de.marble94.shopping_basket.domain.Basket;
import de.marble94.shopping_basket.domain.Inventory;
import de.marble94.shopping_basket.domain.PriceCalculator;
import de.marble94.shopping_basket.domain.User;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

/**
 * Creates users and gives access to their baskets.
 *
 * <p>Users are kept in memory and lost on restart. Each user gets their own empty
 * {@link Basket}, sharing the application's inventory and deals.</p>
 */
@Service
public class UserService {

    private final Map<UUID, User> users = new ConcurrentHashMap<>();
    private final Inventory inventory;
    private final PriceCalculator calculator;

    public UserService(Inventory inventory, PriceCalculator calculator) {
        this.inventory = inventory;
        this.calculator = calculator;
    }

    public User create() {
        var user = new User(UUID.randomUUID(), new Basket(inventory, calculator));
        users.put(user.id(), user);
        return user;
    }

    public Basket basketOf(UUID userId) {
        return Optional.ofNullable(users.get(userId))
                .map(User::basket)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }
}
