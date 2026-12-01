package dev.sumana.smartcommerce.order.service.impl;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.sumana.smartcommerce.order.entity.*;
import dev.sumana.smartcommerce.order.repository.OrderOutboxRepository;
import dev.sumana.smartcommerce.order.service.OrderEventService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Map;
@Service public class OrderEventServiceImpl implements OrderEventService {
 private final OrderOutboxRepository repository;private final ObjectMapper mapper;
 public OrderEventServiceImpl(OrderOutboxRepository repository,ObjectMapper mapper){this.repository=repository;this.mapper=mapper;}
 @Transactional public void record(CustomerOrder order){
  try {
   String json=mapper.writeValueAsString(Map.of("orderId",order.getId(),"customerId",order.getCustomerId(),"sku",order.getSku(),"quantity",order.getQuantity(),"status",order.getStatus(),"eventType","ORDER_STATUS_CHANGED"));
   var event=new OrderOutboxEvent();
   var orderId=order.getId();
   var type=order.getStatus();
   // Set immutable event fields through constructor-free JPA accessors.
   event.setOrderId(orderId);event.setEventType(type);event.setPayload(json);
   repository.save(event);
  }catch(JsonProcessingException e){throw new IllegalStateException("Cannot serialize order event",e);}
 }
}
