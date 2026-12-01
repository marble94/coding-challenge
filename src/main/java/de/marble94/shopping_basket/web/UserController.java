package de.marble94.shopping_basket.web;

import de.marble94.shopping_basket.application.UserService;
import de.marble94.shopping_basket.web.dto.UserResponse;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService users;

    public UserController(UserService users) {
        this.users = users;
    }

    @PostMapping
    public ResponseEntity<UserResponse> create() {
        var user = users.create();
        return ResponseEntity.created(URI.create("/users/" + user.id() + "/basket"))
                .body(new UserResponse(user.id()));
    }
}
