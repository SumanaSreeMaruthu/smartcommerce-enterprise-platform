package dev.sumana.smartcommerce.order.service.impl;
import dev.sumana.smartcommerce.order.service.CustomerOrderService;
import dev.sumana.smartcommerce.order.entity.CustomerOrder;
import dev.sumana.smartcommerce.order.dto.CustomerOrderRequest;
import dev.sumana.smartcommerce.order.repository.CustomerOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service @Transactional
public class CustomerOrderServiceImpl implements CustomerOrderService {
 private final CustomerOrderRepository repository;
 public CustomerOrderServiceImpl(CustomerOrderRepository repository){this.repository=repository;}
 @Transactional(readOnly=true) public List<CustomerOrder> list(){return repository.findAll();}
 @Transactional(readOnly=true) public CustomerOrder get(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"CustomerOrder not found"));}
 public CustomerOrder create(CustomerOrderRequest request){CustomerOrder item=new CustomerOrder();
 item.setCustomerId(request.customerId());
 item.setSku(request.sku());
 item.setQuantity(request.quantity());
 item.setStatus(request.status());
 return repository.save(item);}
 public void delete(Long id){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"CustomerOrder not found");repository.deleteById(id);}
}
