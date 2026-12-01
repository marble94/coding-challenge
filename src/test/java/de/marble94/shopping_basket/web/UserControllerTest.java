package de.marble94.shopping_basket.web;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.marble94.shopping_basket.application.UserService;
import de.marble94.shopping_basket.domain.Basket;
import de.marble94.shopping_basket.domain.Fixtures;
import de.marble94.shopping_basket.domain.PriceCalculator;
import de.marble94.shopping_basket.domain.User;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    UserService users;

    @Test
    void createsUserWithLocationHeader() throws Exception {
        var basket = new Basket(Fixtures.INVENTORY, new PriceCalculator(Fixtures.INVENTORY, List.of()));
        var user = new User(UUID.randomUUID(), basket);
        when(users.create()).thenReturn(user);

        mvc.perform(post("/users"))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/users/" + user.id() + "/basket"))
                .andExpect(jsonPath("$.id").value(user.id().toString()));
    }
}
