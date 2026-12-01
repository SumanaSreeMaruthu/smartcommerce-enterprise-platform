package dev.sumana.smartcommerce.cart.controller;
import dev.sumana.smartcommerce.cart.dto.*;
import dev.sumana.smartcommerce.cart.service.RedisCartService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/customer-carts/{customerId}")
public class RedisCartController {
 private final RedisCartService service;
 public RedisCartController(RedisCartService service){this.service=service;}
 @GetMapping public RedisCartResponse get(@PathVariable String customerId){return service.get(customerId);}
 @PostMapping("/items") public RedisCartResponse add(@PathVariable String customerId,@Valid @RequestBody RedisCartRequest request){return service.add(customerId,request);}
 @DeleteMapping("/items/{sku}") public RedisCartResponse remove(@PathVariable String customerId,@PathVariable String sku){return service.remove(customerId,sku);}
 @DeleteMapping @ResponseStatus(HttpStatus.NO_CONTENT) public void clear(@PathVariable String customerId){service.clear(customerId);}
}
