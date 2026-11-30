package dev.sumana.smartcommerce.payment.controller;
import dev.sumana.smartcommerce.payment.dto.ChargeRequest;
import dev.sumana.smartcommerce.payment.entity.Payment;
import dev.sumana.smartcommerce.payment.service.CheckoutPaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/checkout-payments")
public class CheckoutPaymentController {
 private final CheckoutPaymentService service;
 public CheckoutPaymentController(CheckoutPaymentService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Payment charge(@Valid @RequestBody ChargeRequest request){return service.charge(request);}
}
