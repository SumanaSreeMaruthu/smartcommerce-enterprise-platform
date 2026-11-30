package dev.sumana.smartcommerce.inventory.controller;
import dev.sumana.smartcommerce.inventory.entity.StockItem;
import dev.sumana.smartcommerce.inventory.dto.StockItemRequest;
import dev.sumana.smartcommerce.inventory.service.StockItemService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/stock")
public class StockItemController {
 private final StockItemService service;
 public StockItemController(StockItemService service){this.service=service;}
 @GetMapping public List<StockItem> list(){return service.list();}
 @GetMapping("/{id}") public StockItem get(@PathVariable Long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public StockItem create(@Valid @RequestBody StockItemRequest request){return service.create(request);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
