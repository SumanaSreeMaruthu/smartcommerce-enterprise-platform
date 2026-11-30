package dev.sumana.smartcommerce.payment.repository;
import dev.sumana.smartcommerce.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentRepository extends JpaRepository<Payment,Long> {}
