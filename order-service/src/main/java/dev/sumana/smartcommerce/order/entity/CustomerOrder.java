package dev.sumana.smartcommerce.order.entity;
import jakarta.persistence.*;
@Entity @Table(name="orders",uniqueConstraints=@UniqueConstraint(columnNames="checkoutKey"))
public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String customerId;private String sku;private Integer quantity;private String status;
 @Column(unique=true) private String checkoutKey;
 public Long getId(){return id;}
 public String getCustomerId(){return customerId;}public void setCustomerId(String v){customerId=v;}
 public String getSku(){return sku;}public void setSku(String v){sku=v;}
 public Integer getQuantity(){return quantity;}public void setQuantity(Integer v){quantity=v;}
 public String getStatus(){return status;}public void setStatus(String v){status=v;}
 public String getCheckoutKey(){return checkoutKey;}public void setCheckoutKey(String v){checkoutKey=v;}
}
