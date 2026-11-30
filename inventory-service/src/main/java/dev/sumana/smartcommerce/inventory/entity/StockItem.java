package dev.sumana.smartcommerce.inventory.entity;
import jakarta.persistence.*;
@Entity
@Table(name="stock")
public class StockItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String sku;
 private Integer available;
 private Integer reserved;
 public Long getId(){return id;}
 public String getSku(){return sku;}
 public void setSku(String value){this.sku=value;}
 public Integer getAvailable(){return available;}
 public void setAvailable(Integer value){this.available=value;}
 public Integer getReserved(){return reserved;}
 public void setReserved(Integer value){this.reserved=value;}
}
