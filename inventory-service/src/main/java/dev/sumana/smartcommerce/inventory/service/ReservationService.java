package dev.sumana.smartcommerce.inventory.service;
import dev.sumana.smartcommerce.inventory.dto.*;
public interface ReservationService { ReservationResponse reserve(ReservationRequest request); ReservationResponse release(String referenceId); }
