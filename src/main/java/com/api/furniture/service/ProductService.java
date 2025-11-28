package com.api.furniture.service;

import com.api.furniture.dto.ProductRequest;
import com.api.furniture.dto.ProductResponse;
import java.util.List;

public interface ProductService {
    List<ProductResponse> findAll();
    List<ProductResponse> findAll(int page, int pageSize);
    ProductResponse findById(Integer id);
    ProductResponse create(ProductRequest request);
    ProductResponse update(Integer id, ProductRequest request);
    void delete(Integer id);
    
    // Métodos personalizados
    ProductResponse findBySku(String sku);
    List<ProductResponse> findAllActiveProducts();
    //List<ProductResponse> findAllActiveProducts(int page, int pageSize);
    List<ProductResponse> findByCategoryId(Integer categoryId);
    List<ProductResponse> findByNameContaining(String name);
    List<ProductResponse> findByPriceRange(Double minPrice, Double maxPrice);
    List<ProductResponse> findByCategoryIds(List<Integer> categoryIds);
    Long countActiveProducts();
}