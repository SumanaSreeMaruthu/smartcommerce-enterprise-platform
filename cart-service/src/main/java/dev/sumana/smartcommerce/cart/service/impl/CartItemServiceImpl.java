package dev.sumana.smartcommerce.cart.service.impl;
import dev.sumana.smartcommerce.cart.service.CartItemService;
import dev.sumana.smartcommerce.cart.entity.CartItem;
import dev.sumana.smartcommerce.cart.dto.CartItemRequest;
import dev.sumana.smartcommerce.cart.repository.CartItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service @Transactional
public class CartItemServiceImpl implements CartItemService {
 private final CartItemRepository repository;
 public CartItemServiceImpl(CartItemRepository repository){this.repository=repository;}
 @Transactional(readOnly=true) public List<CartItem> list(){return repository.findAll();}
 @Transactional(readOnly=true) public CartItem get(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"CartItem not found"));}
 public CartItem create(CartItemRequest request){CartItem item=new CartItem();
 item.setCustomerId(request.customerId());
 item.setSku(request.sku());
 item.setQuantity(request.quantity());
 return repository.save(item);}
 public void delete(Long id){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"CartItem not found");repository.deleteById(id);}
}
