package dev.sumana.smartcommerce.cart.dto;
import jakarta.validation.constraints.*;
public record CartItemRequest(@NotBlank String customerId, @NotBlank String sku, @Min(0) Integer quantity) {}
