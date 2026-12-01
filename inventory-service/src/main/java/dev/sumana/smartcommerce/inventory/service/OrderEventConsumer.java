package dev.sumana.smartcommerce.inventory.service;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.sumana.smartcommerce.inventory.entity.OrderEventReceipt;
import dev.sumana.smartcommerce.inventory.repository.OrderEventReceiptRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
@Component public class OrderEventConsumer {
 private final OrderEventReceiptRepository repository;private final ObjectMapper mapper;
 public OrderEventConsumer(OrderEventReceiptRepository repository,ObjectMapper mapper){this.repository=repository;this.mapper=mapper;}
 @KafkaListener(topics="smartcommerce.order-events",groupId="inventory-order-events")
 @Transactional public void onOrderEvent(String payload) throws Exception {
  JsonNode event=mapper.readTree(payload);
  String key=event.path("orderId").asText()+":"+event.path("status").asText();
  if(repository.existsByEventKey(key))return;
  var receipt=new OrderEventReceipt();receipt.setEventKey(key);receipt.setStatus(event.path("status").asText());repository.save(receipt);
 }
}
