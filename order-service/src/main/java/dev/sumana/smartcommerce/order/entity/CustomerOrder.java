package dev.sumana.smartcommerce.order.entity;
import jakarta.persistence.*;
@Entity
@Table(name="orders")
public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String customerId;
 private String sku;
 private Integer quantity;
 private String status;
 public Long getId(){return id;}
 public String getCustomerId(){return customerId;}
 public void setCustomerId(String value){this.customerId=value;}
 public String getSku(){return sku;}
 public void setSku(String value){this.sku=value;}
 public Integer getQuantity(){return quantity;}
 public void setQuantity(Integer value){this.quantity=value;}
 public String getStatus(){return status;}
 public void setStatus(String value){this.status=value;}
}
