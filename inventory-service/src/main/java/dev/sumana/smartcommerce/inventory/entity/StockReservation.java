package dev.sumana.smartcommerce.inventory.entity;
import jakarta.persistence.*;
@Entity @Table(name="stock_reservations",uniqueConstraints=@UniqueConstraint(columnNames="referenceId"))
public class StockReservation {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String sku;
 @Column(nullable=false) private int quantity;
 @Column(nullable=false,unique=true) private String referenceId;
 @Column(nullable=false) private String status;
 public Long getId(){return id;}
 public String getSku(){return sku;} public void setSku(String v){sku=v;}
 public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
 public String getReferenceId(){return referenceId;} public void setReferenceId(String v){referenceId=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
