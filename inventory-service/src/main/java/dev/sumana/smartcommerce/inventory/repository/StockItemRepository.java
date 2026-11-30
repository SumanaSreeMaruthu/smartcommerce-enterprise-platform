package dev.sumana.smartcommerce.inventory.repository;
import dev.sumana.smartcommerce.inventory.entity.StockItem;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.Optional;
public interface StockItemRepository extends JpaRepository<StockItem,Long>{
 Optional<StockItem> findBySku(String sku);
 @Modifying @Query("update StockItem s set s.available=s.available-:qty,s.reserved=s.reserved+:qty where s.sku=:sku and s.available>=:qty")
 int reserve(@Param("sku") String sku,@Param("qty") int qty);
 @Modifying @Query("update StockItem s set s.available=s.available+:qty,s.reserved=s.reserved-:qty where s.sku=:sku and s.reserved>=:qty")
 int release(@Param("sku") String sku,@Param("qty") int qty);
}
