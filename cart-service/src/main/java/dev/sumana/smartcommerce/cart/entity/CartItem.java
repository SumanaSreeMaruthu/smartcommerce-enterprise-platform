package dev.sumana.smartcommerce.cart.entity;
import jakarta.persistence.*;
@Entity
@Table(name="carts")
public class CartItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String customerId;
 private String sku;
 private Integer quantity;
 public Long getId(){return id;}
 public String getCustomerId(){return customerId;}
 public void setCustomerId(String value){this.customerId=value;}
 public String getSku(){return sku;}
 public void setSku(String value){this.sku=value;}
 public Integer getQuantity(){return quantity;}
 public void setQuantity(Integer value){this.quantity=value;}
}
