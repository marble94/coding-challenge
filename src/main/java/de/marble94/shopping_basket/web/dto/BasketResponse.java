package de.marble94.shopping_basket.web.dto;

import java.util.Map;

public record BasketResponse(Map<String, Integer> items, TotalResponse total) {}
