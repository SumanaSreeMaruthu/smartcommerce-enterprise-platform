package dev.sumana.smartcommerce.order.service;
import dev.sumana.smartcommerce.order.repository.OrderOutboxRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.concurrent.TimeUnit;
@Component public class OrderEventPublisher {
 private final OrderOutboxRepository repository;private final KafkaTemplate<String,String> kafka;
 public OrderEventPublisher(OrderOutboxRepository repository,KafkaTemplate<String,String> kafka){this.repository=repository;this.kafka=kafka;}
 @Scheduled(fixedDelayString="${app.outbox.poll-ms:3000}")
 @Transactional
 public void publish(){
  for(var event:repository.findTop50ByPublishedAtIsNullOrderByIdAsc()){
   try {
    kafka.send("smartcommerce.order-events",event.getOrderId().toString(),event.getPayload()).get(5,TimeUnit.SECONDS);
    event.setPublishedAt(Instant.now());
    repository.save(event);
   }catch(Exception e){break;}
  }
 }
}
