package de.marble94.shopping_basket.domain;

import java.util.UUID;

public record User(UUID id, Basket basket) {}
