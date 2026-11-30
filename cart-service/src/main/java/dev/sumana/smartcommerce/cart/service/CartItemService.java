package dev.sumana.smartcommerce.cart.service;
import dev.sumana.smartcommerce.cart.entity.CartItem;
import dev.sumana.smartcommerce.cart.dto.CartItemRequest;
import java.util.List;
public interface CartItemService { List<CartItem> list(); CartItem get(Long id); CartItem create(CartItemRequest request); void delete(Long id); }
