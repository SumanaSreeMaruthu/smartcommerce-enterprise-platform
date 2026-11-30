package dev.sumana.smartcommerce.payment.entity;
import jakarta.persistence.*;
@Entity
@Table(name="payments")
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long orderId;
 private java.math.BigDecimal amount;
 private String status;
 private String idempotencyKey;
 public Long getId(){return id;}
 public Long getOrderId(){return orderId;}
 public void setOrderId(Long value){this.orderId=value;}
 public java.math.BigDecimal getAmount(){return amount;}
 public void setAmount(java.math.BigDecimal value){this.amount=value;}
 public String getStatus(){return status;}
 public void setStatus(String value){this.status=value;}
 public String getIdempotencyKey(){return idempotencyKey;}
 public void setIdempotencyKey(String value){this.idempotencyKey=value;}
}
