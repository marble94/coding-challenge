package de.marble94.shopping_basket.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import de.marble94.shopping_basket.application.UserNotFoundException;
import de.marble94.shopping_basket.application.UserService;
import de.marble94.shopping_basket.domain.Basket;
import de.marble94.shopping_basket.domain.Fixtures;
import de.marble94.shopping_basket.domain.PriceCalculator;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(BasketController.class)
class BasketControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    UserService users;

    private final UUID userId = UUID.randomUUID();
    private final Basket basket = new Basket(Fixtures.INVENTORY, new PriceCalculator(Fixtures.INVENTORY, List.of()));

    @Test
    void scansItem() throws Exception {
        when(users.basketOf(userId)).thenReturn(basket);

        mvc.perform(post("/users/{id}/basket/items", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\"A0001\"}"))
                .andExpect(status().isNoContent());

        assertThat(basket.items()).containsEntry("A0001", 1);
    }

    @Test
    void returnsTotal() throws Exception {
        basket.scan("A0001");
        when(users.basketOf(userId)).thenReturn(basket);

        mvc.perform(get("/users/{id}/basket/total", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(12.99))
                .andExpect(jsonPath("$.currency").value("EUR"));
    }

    @Test
    void rejectsBlankCode() throws Exception {
        mvc.perform(post("/users/{id}/basket/items", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\" \"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void unknownProductIs404() throws Exception {
        when(users.basketOf(userId)).thenReturn(basket);

        mvc.perform(post("/users/{id}/basket/items", userId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\"X999\"}"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Unknown product: X999"));
    }

    @Test
    void unknownUserIs404() throws Exception {
        when(users.basketOf(userId)).thenThrow(new UserNotFoundException(userId));

        mvc.perform(get("/users/{id}/basket/total", userId)).andExpect(status().isNotFound());
    }
}
