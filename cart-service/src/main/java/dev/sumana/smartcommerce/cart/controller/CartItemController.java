package dev.sumana.smartcommerce.cart.controller;
import dev.sumana.smartcommerce.cart.entity.CartItem;
import dev.sumana.smartcommerce.cart.dto.CartItemRequest;
import dev.sumana.smartcommerce.cart.service.CartItemService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/carts")
public class CartItemController {
 private final CartItemService service;
 public CartItemController(CartItemService service){this.service=service;}
 @GetMapping public List<CartItem> list(){return service.list();}
 @GetMapping("/{id}") public CartItem get(@PathVariable Long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public CartItem create(@Valid @RequestBody CartItemRequest request){return service.create(request);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
