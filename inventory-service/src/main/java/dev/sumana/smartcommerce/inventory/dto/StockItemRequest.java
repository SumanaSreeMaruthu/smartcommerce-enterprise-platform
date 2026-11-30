package dev.sumana.smartcommerce.inventory.dto;
import jakarta.validation.constraints.*;
public record StockItemRequest(@NotBlank String sku, @Min(0) Integer available, Integer reserved) {}
