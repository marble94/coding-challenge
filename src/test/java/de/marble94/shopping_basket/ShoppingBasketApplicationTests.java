package de.marble94.shopping_basket;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ShoppingBasketApplicationTests {

    @Autowired
    MockMvc mvc;

    @Test
    void scansItemsAndAppliesConfiguredDeals() throws Exception {
        String body = mvc.perform(post("/users"))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        String id = JsonPath.read(body, "$.id");

        for (String code : new String[] {"A0002", "A0001", "A0002"}) {
            mvc.perform(post("/users/{id}/basket/items", id)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content("{\"code\":\"" + code + "\"}"))
                    .andExpect(status().isNoContent());
        }

        mvc.perform(get("/users/{id}/basket/total", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(15.68));
    }
}
