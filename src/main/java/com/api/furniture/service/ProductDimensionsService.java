package com.api.furniture.service;

import com.api.furniture.dto.ProductDimensionsRequest;
import com.api.furniture.dto.ProductDimensionsResponse;
import java.util.List;

public interface ProductDimensionsService {
    List<ProductDimensionsResponse> findAll();
    List<ProductDimensionsResponse> findAll(int page, int pageSize);
    ProductDimensionsResponse findById(Integer id);
    ProductDimensionsResponse create(ProductDimensionsRequest request);
    ProductDimensionsResponse update(Integer id, ProductDimensionsRequest request);
    void delete(Integer id);
    
    // Métodos personalizados
    ProductDimensionsResponse findByProductId(Integer productId);
    List<ProductDimensionsResponse> findByProductIds(List<Integer> productIds);
    List<ProductDimensionsResponse> findByDimensionsRange(Double minLength, Double maxLength, 
                                                         Double minWidth, Double maxWidth, 
                                                         Double minHeight, Double maxHeight);
}