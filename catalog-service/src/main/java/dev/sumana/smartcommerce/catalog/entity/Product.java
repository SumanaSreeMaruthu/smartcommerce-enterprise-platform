package dev.sumana.smartcommerce.catalog.entity;
import jakarta.persistence.*;
@Entity
@Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name;
 private String description;
 private java.math.BigDecimal price;
 private String category;
 public Long getId(){return id;}
 public String getName(){return name;}
 public void setName(String value){this.name=value;}
 public String getDescription(){return description;}
 public void setDescription(String value){this.description=value;}
 public java.math.BigDecimal getPrice(){return price;}
 public void setPrice(java.math.BigDecimal value){this.price=value;}
 public String getCategory(){return category;}
 public void setCategory(String value){this.category=value;}
}
