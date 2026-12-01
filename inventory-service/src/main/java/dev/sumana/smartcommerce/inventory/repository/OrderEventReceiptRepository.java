package dev.sumana.smartcommerce.inventory.repository;
import dev.sumana.smartcommerce.inventory.entity.OrderEventReceipt;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderEventReceiptRepository extends JpaRepository<OrderEventReceipt,Long>{boolean existsByEventKey(String key);}
