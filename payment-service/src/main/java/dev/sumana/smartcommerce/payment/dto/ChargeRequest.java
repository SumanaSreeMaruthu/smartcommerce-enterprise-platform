package dev.sumana.smartcommerce.payment.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record ChargeRequest(@NotNull Long orderId,@NotNull @DecimalMin("0.01") BigDecimal amount,@NotBlank String idempotencyKey) {}
