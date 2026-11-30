package dev.sumana.smartcommerce.payment.dto;
import jakarta.validation.constraints.*;
public record PaymentRequest(Long orderId, java.math.BigDecimal amount, String status, @NotBlank String idempotencyKey) {}
