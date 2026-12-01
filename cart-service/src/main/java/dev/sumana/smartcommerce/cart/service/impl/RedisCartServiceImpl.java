package dev.sumana.smartcommerce.cart.service.impl;
import dev.sumana.smartcommerce.cart.dto.*;
import dev.sumana.smartcommerce.cart.service.RedisCartService;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.util.*;
@Service public class RedisCartServiceImpl implements RedisCartService {
 private static final Duration TTL=Duration.ofDays(7);
 private final StringRedisTemplate redis;
 public RedisCartServiceImpl(StringRedisTemplate redis){this.redis=redis;}
 private String key(String customerId){return "cart:"+customerId;}
 public RedisCartResponse get(String customerId){
  Map<Object,Object> values=redis.opsForHash().entries(key(customerId));
  Map<String,Integer> items=new TreeMap<>();
  values.forEach((sku,quantity)->items.put(sku.toString(),Integer.parseInt(quantity.toString())));
  return new RedisCartResponse(customerId,items,items.values().stream().mapToInt(Integer::intValue).sum());
 }
 public RedisCartResponse add(String customerId,RedisCartRequest request){
  redis.opsForHash().increment(key(customerId),request.sku(),request.quantity());
  redis.expire(key(customerId),TTL);
  return get(customerId);
 }
 public RedisCartResponse remove(String customerId,String sku){redis.opsForHash().delete(key(customerId),sku);return get(customerId);}
 public void clear(String customerId){redis.delete(key(customerId));}
}
