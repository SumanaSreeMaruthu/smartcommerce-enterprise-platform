package dev.sumana.smartcommerce.catalog.service.impl;
import dev.sumana.smartcommerce.catalog.service.ProductService;
import dev.sumana.smartcommerce.catalog.entity.Product;
import dev.sumana.smartcommerce.catalog.dto.ProductRequest;
import dev.sumana.smartcommerce.catalog.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service @Transactional
public class ProductServiceImpl implements ProductService {
 private final ProductRepository repository;
 public ProductServiceImpl(ProductRepository repository){this.repository=repository;}
 @Transactional(readOnly=true) public List<Product> list(){return repository.findAll();}
 @Transactional(readOnly=true) public Product get(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));}
 public Product create(ProductRequest request){Product item=new Product();
 item.setName(request.name());
 item.setDescription(request.description());
 item.setPrice(request.price());
 item.setCategory(request.category());
 return repository.save(item);}
 public void delete(Long id){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found");repository.deleteById(id);}
}
