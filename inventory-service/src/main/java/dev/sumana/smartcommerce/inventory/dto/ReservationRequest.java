package dev.sumana.smartcommerce.inventory.dto;
import jakarta.validation.constraints.*;
public record ReservationRequest(@NotBlank String sku,@NotNull @Min(1) Integer quantity,@NotBlank String referenceId) {}
