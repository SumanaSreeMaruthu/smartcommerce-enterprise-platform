package dev.sumana.smartcommerce.catalog.controller;
import dev.sumana.smartcommerce.catalog.entity.Product;
import dev.sumana.smartcommerce.catalog.dto.ProductRequest;
import dev.sumana.smartcommerce.catalog.service.ProductService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/products")
public class ProductController {
 private final ProductService service;
 public ProductController(ProductService service){this.service=service;}
 @GetMapping public List<Product> list(){return service.list();}
 @GetMapping("/{id}") public Product get(@PathVariable Long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Product create(@Valid @RequestBody ProductRequest request){return service.create(request);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
