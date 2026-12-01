package dev.sumana.smartcommerce.order.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="order_outbox")
public class OrderOutboxEvent {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private Long orderId;
 @Column(nullable=false) private String eventType;
 @Column(nullable=false,length=2048) private String payload;
 @Column(nullable=false) private Instant createdAt=Instant.now();
 private Instant publishedAt;
 public void setOrderId(Long v){orderId=v;} public void setEventType(String v){eventType=v;} public void setPayload(String v){payload=v;}
 public Long getId(){return id;} public Long getOrderId(){return orderId;} public String getEventType(){return eventType;} public String getPayload(){return payload;}
 public Instant getPublishedAt(){return publishedAt;} public void setPublishedAt(Instant value){publishedAt=value;}
}
