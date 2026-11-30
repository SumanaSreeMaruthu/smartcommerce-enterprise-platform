package dev.sumana.smartcommerce.catalog.repository;
import dev.sumana.smartcommerce.catalog.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product,Long> {}
