package dev.sumana.smartcommerce.payment.controller;
import dev.sumana.smartcommerce.payment.entity.Payment;
import dev.sumana.smartcommerce.payment.dto.PaymentRequest;
import dev.sumana.smartcommerce.payment.service.PaymentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/payments")
public class PaymentController {
 private final PaymentService service;
 public PaymentController(PaymentService service){this.service=service;}
 @GetMapping public List<Payment> list(){return service.list();}
 @GetMapping("/{id}") public Payment get(@PathVariable Long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Payment create(@Valid @RequestBody PaymentRequest request){return service.create(request);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
