package dev.sumana.smartcommerce.cart.dto;
import java.util.Map;
public record RedisCartResponse(String customerId,Map<String,Integer> items,int totalQuantity) {}
