package dev.sumana.smartcommerce.payment.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="payments",uniqueConstraints=@UniqueConstraint(columnNames="idempotencyKey"))
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long orderId;
 @Column(precision=19,scale=2) private BigDecimal amount;
 private String status;
 @Column(nullable=false,unique=true) private String idempotencyKey;
 public Long getId(){return id;}
 public Long getOrderId(){return orderId;} public void setOrderId(Long v){orderId=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public String getIdempotencyKey(){return idempotencyKey;} public void setIdempotencyKey(String v){idempotencyKey=v;}
}
