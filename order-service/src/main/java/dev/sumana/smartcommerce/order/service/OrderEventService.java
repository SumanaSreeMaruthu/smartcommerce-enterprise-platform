package dev.sumana.smartcommerce.order.service;
import dev.sumana.smartcommerce.order.entity.CustomerOrder;
public interface OrderEventService {void record(CustomerOrder order);}
