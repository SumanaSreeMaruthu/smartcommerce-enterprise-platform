package dev.sumana.smartcommerce.order.controller;
import dev.sumana.smartcommerce.order.dto.CheckoutRequest;
import dev.sumana.smartcommerce.order.entity.CustomerOrder;
import dev.sumana.smartcommerce.order.service.CheckoutService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/checkout")
public class CheckoutController {
 private final CheckoutService service;
 public CheckoutController(CheckoutService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public CustomerOrder checkout(@Valid @RequestBody CheckoutRequest request){return service.checkout(request);}
}
