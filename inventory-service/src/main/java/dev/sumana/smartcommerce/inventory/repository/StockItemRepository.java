package dev.sumana.smartcommerce.inventory.repository;
import dev.sumana.smartcommerce.inventory.entity.StockItem;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StockItemRepository extends JpaRepository<StockItem,Long> {}
