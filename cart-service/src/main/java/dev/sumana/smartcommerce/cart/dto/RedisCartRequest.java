package dev.sumana.smartcommerce.cart.dto;
import jakarta.validation.constraints.*;
public record RedisCartRequest(@NotBlank String sku,@NotNull @Min(1) Integer quantity) {}
