package dev.sumana.smartcommerce.payment.service;
import dev.sumana.smartcommerce.payment.dto.ChargeRequest;
import dev.sumana.smartcommerce.payment.entity.Payment;
public interface CheckoutPaymentService {Payment charge(ChargeRequest request);}
