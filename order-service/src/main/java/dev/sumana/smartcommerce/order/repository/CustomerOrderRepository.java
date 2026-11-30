package dev.sumana.smartcommerce.order.repository;
import dev.sumana.smartcommerce.order.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder,Long>{Optional<CustomerOrder> findByCheckoutKey(String checkoutKey);}
