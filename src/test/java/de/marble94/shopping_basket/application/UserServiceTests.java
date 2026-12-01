package de.marble94.shopping_basket.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import de.marble94.shopping_basket.domain.Fixtures;
import de.marble94.shopping_basket.domain.PriceCalculator;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class UserServiceTest {

    private final UserService service =
            new UserService(Fixtures.INVENTORY, new PriceCalculator(Fixtures.INVENTORY, List.of()));

    @Test
    void createsUserWithEmptyBasket() {
        var user = service.create();
        assertThat(service.basketOf(user.id()).items()).isEmpty();
    }

    @Test
    void eachUserHasOwnBasket() {
        var alice = service.create();
        var bob = service.create();
        service.basketOf(alice.id()).scan("A0001");
        assertThat(service.basketOf(bob.id()).items()).isEmpty();
    }

    @Test
    void rejectsUnknownUser() {
        var unknown = UUID.randomUUID();
        assertThatThrownBy(() -> service.basketOf(unknown))
                .isInstanceOf(UserNotFoundException.class)
                .hasMessage("Unknown user: " + unknown);
    }
}
