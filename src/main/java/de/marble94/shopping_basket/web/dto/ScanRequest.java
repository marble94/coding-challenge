package de.marble94.shopping_basket.web.dto;

import jakarta.validation.constraints.NotBlank;

public record ScanRequest(@NotBlank String code) {}
