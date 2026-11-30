package dev.sumana.smartcommerce.inventory.service.impl;
import dev.sumana.smartcommerce.inventory.service.StockItemService;
import dev.sumana.smartcommerce.inventory.entity.StockItem;
import dev.sumana.smartcommerce.inventory.dto.StockItemRequest;
import dev.sumana.smartcommerce.inventory.repository.StockItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service @Transactional
public class StockItemServiceImpl implements StockItemService {
 private final StockItemRepository repository;
 public StockItemServiceImpl(StockItemRepository repository){this.repository=repository;}
 @Transactional(readOnly=true) public List<StockItem> list(){return repository.findAll();}
 @Transactional(readOnly=true) public StockItem get(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"StockItem not found"));}
 public StockItem create(StockItemRequest request){StockItem item=new StockItem();
 item.setSku(request.sku());
 item.setAvailable(request.available());
 item.setReserved(request.reserved());
 return repository.save(item);}
 public void delete(Long id){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"StockItem not found");repository.deleteById(id);}
}
