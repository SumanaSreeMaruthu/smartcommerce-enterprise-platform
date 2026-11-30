package dev.sumana.smartcommerce.order.controller;
import dev.sumana.smartcommerce.order.entity.CustomerOrder;
import dev.sumana.smartcommerce.order.dto.CustomerOrderRequest;
import dev.sumana.smartcommerce.order.service.CustomerOrderService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/orders")
public class CustomerOrderController {
 private final CustomerOrderService service;
 public CustomerOrderController(CustomerOrderService service){this.service=service;}
 @GetMapping public List<CustomerOrder> list(){return service.list();}
 @GetMapping("/{id}") public CustomerOrder get(@PathVariable Long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public CustomerOrder create(@Valid @RequestBody CustomerOrderRequest request){return service.create(request);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
