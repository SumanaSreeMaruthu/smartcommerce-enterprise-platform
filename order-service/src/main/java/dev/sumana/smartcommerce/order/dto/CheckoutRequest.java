package dev.sumana.smartcommerce.order.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record CheckoutRequest(@NotBlank String customerId,@NotBlank String sku,@NotNull @Min(1) Integer quantity,@NotNull @DecimalMin("0.01") BigDecimal amount,@NotBlank String checkoutKey) {}
