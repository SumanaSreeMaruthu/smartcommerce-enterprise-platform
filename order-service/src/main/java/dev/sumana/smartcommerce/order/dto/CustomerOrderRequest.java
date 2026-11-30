package dev.sumana.smartcommerce.order.dto;
import jakarta.validation.constraints.*;
public record CustomerOrderRequest(@NotBlank String customerId, @NotBlank String sku, @Min(0) Integer quantity, String status) {}
