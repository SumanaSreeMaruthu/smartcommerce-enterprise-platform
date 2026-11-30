package dev.sumana.smartcommerce.catalog.service;
import dev.sumana.smartcommerce.catalog.entity.Product;
import dev.sumana.smartcommerce.catalog.dto.ProductRequest;
import java.util.List;
public interface ProductService { List<Product> list(); Product get(Long id); Product create(ProductRequest request); void delete(Long id); }
