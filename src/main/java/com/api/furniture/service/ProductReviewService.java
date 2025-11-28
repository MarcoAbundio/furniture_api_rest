package com.api.furniture.service;

import com.api.furniture.dto.ProductReviewRequest;
import com.api.furniture.dto.ProductReviewResponse;
import java.util.List;

public interface ProductReviewService {
    List<ProductReviewResponse> findAll();
    List<ProductReviewResponse> findAll(int page, int pageSize);
    ProductReviewResponse findById(Integer id);
    ProductReviewResponse create(ProductReviewRequest request);
    ProductReviewResponse update(Integer id, ProductReviewRequest request);
    void delete(Integer id);
    
    // Métodos personalizados
    List<ProductReviewResponse> findByProductId(Integer productId);
    List<ProductReviewResponse> findByProductIdOrderByDateDesc(Integer productId);
    Double getAverageRatingByProductId(Integer productId);
    Long countByProductId(Integer productId);
    List<ProductReviewResponse> findByRatingGreaterThanEqual(Integer minRating);
    List<Object[]> findProductsWithAverageRatingAbove(Double minRating);
}