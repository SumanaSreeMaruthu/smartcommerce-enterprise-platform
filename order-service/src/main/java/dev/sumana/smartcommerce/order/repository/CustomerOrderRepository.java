package dev.sumana.smartcommerce.order.repository;
import dev.sumana.smartcommerce.order.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder,Long> {}
