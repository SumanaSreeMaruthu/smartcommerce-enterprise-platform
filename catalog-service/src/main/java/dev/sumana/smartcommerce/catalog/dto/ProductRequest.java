package dev.sumana.smartcommerce.catalog.dto;
import jakarta.validation.constraints.*;
public record ProductRequest(@NotBlank String name, String description, java.math.BigDecimal price, String category) {}
