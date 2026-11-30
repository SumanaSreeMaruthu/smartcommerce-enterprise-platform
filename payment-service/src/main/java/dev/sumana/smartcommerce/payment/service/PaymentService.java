package dev.sumana.smartcommerce.payment.service;
import dev.sumana.smartcommerce.payment.entity.Payment;
import dev.sumana.smartcommerce.payment.dto.PaymentRequest;
import java.util.List;
public interface PaymentService { List<Payment> list(); Payment get(Long id); Payment create(PaymentRequest request); void delete(Long id); }
