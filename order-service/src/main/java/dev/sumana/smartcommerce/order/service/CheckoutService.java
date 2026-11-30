package dev.sumana.smartcommerce.order.service;
import dev.sumana.smartcommerce.order.dto.CheckoutRequest;
import dev.sumana.smartcommerce.order.entity.CustomerOrder;
public interface CheckoutService {CustomerOrder checkout(CheckoutRequest request);}
