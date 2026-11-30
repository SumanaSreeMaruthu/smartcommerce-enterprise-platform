package dev.sumana.smartcommerce.inventory.controller;
import dev.sumana.smartcommerce.inventory.dto.*;
import dev.sumana.smartcommerce.inventory.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/reservations")
public class ReservationController {
 private final ReservationService service;
 public ReservationController(ReservationService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public ReservationResponse reserve(@Valid @RequestBody ReservationRequest request){return service.reserve(request);}
 @PostMapping("/{referenceId}/release") public ReservationResponse release(@PathVariable String referenceId){return service.release(referenceId);}
}
