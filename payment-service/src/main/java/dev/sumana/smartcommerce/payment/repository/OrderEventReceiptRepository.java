package dev.sumana.smartcommerce.payment.repository;
import dev.sumana.smartcommerce.payment.entity.OrderEventReceipt;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderEventReceiptRepository extends JpaRepository<OrderEventReceipt,Long>{boolean existsByEventKey(String key);}
