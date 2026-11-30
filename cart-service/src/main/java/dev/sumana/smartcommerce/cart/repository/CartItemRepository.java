package dev.sumana.smartcommerce.cart.repository;
import dev.sumana.smartcommerce.cart.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CartItemRepository extends JpaRepository<CartItem,Long> {}
