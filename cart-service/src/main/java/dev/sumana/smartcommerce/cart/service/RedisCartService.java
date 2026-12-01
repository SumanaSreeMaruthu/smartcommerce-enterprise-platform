package dev.sumana.smartcommerce.cart.service;
import dev.sumana.smartcommerce.cart.dto.*;
public interface RedisCartService {RedisCartResponse get(String customerId);RedisCartResponse add(String customerId,RedisCartRequest request);RedisCartResponse remove(String customerId,String sku);void clear(String customerId);}
