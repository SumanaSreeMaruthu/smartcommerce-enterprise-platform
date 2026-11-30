package dev.sumana.smartcommerce.inventory.repository;
import dev.sumana.smartcommerce.inventory.entity.StockReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface StockReservationRepository extends JpaRepository<StockReservation,Long>{Optional<StockReservation> findByReferenceId(String referenceId);}
