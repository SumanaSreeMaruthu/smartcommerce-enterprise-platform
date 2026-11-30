package dev.sumana.smartcommerce.inventory.service;
import dev.sumana.smartcommerce.inventory.entity.StockItem;
import dev.sumana.smartcommerce.inventory.dto.StockItemRequest;
import java.util.List;
public interface StockItemService { List<StockItem> list(); StockItem get(Long id); StockItem create(StockItemRequest request); void delete(Long id); }
