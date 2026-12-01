package dev.sumana.smartcommerce.inventory.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name="order_event_receipts",uniqueConstraints=@UniqueConstraint(columnNames="eventKey"))
public class OrderEventReceipt {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String eventKey;
 @Column(nullable=false) private String status;
 private Instant processedAt=Instant.now();
 public void setEventKey(String v){eventKey=v;}public void setStatus(String v){status=v;}
}
