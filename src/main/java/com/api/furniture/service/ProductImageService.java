package com.api.furniture.service;

import com.api.furniture.dto.ProductImageRequest;
import com.api.furniture.dto.ProductImageResponse;
import java.util.List;

public interface ProductImageService {
    List<ProductImageResponse> findAll();
    List<ProductImageResponse> findAll(int page, int pageSize);
    ProductImageResponse findById(Integer id);
    ProductImageResponse create(ProductImageRequest request);
    ProductImageResponse update(Integer id, ProductImageRequest request);
    void delete(Integer id);
    
    // Métodos personalizados
    List<ProductImageResponse> findByProductId(Integer productId);
    List<ProductImageResponse> findByProductIdOrderByDisplayOrder(Integer productId);
    ProductImageResponse findPrimaryImageByProductId(Integer productId);
    Long countByProductId(Integer productId);
    void deleteByProductId(Integer productId);
}