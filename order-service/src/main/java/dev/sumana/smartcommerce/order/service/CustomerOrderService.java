package dev.sumana.smartcommerce.order.service;
import dev.sumana.smartcommerce.order.entity.CustomerOrder;
import dev.sumana.smartcommerce.order.dto.CustomerOrderRequest;
import java.util.List;
public interface CustomerOrderService { List<CustomerOrder> list(); CustomerOrder get(Long id); CustomerOrder create(CustomerOrderRequest request); void delete(Long id); }
