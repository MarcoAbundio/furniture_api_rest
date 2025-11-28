package com.api.furniture.mapper;

import com.api.furniture.model.ProductReview;
import com.api.furniture.dto.ProductReviewRequest;
import com.api.furniture.dto.ProductReviewResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductReviewMapper {
    
    public ProductReviewResponse toResponse(ProductReview review) {
        Integer productId = review.getProduct() != null ? review.getProduct().getId() : null;
        Integer userId = review.getUser_id() != null ? review.getUser_id() : null;
        
        return ProductReviewResponse.builder()
                .id(review.getId())
                .productId(productId)
                .userId(userId)
                .rating(review.getRating())
                .comment(review.getComment())
                .createdAt(review.getCreatedAt())
                .build();
    }
    
    public ProductReview toEntity(ProductReviewRequest reviewRequest) {
        ProductReview review = new ProductReview();
        if (reviewRequest.getProductId() != null) {
            review.setProduct(com.api.furniture.model.Product.builder().id(reviewRequest.getProductId()).build());
        }
        if (reviewRequest.getUserId() != null) {
            review.setUser_id(reviewRequest.getUserId());
        }
        review.setRating(reviewRequest.getRating());
        review.setComment(reviewRequest.getComment());
        return review;
    }
    
    public void copyToEntity(ProductReviewRequest reviewRequest, ProductReview review) {
        if (reviewRequest.getProductId() != null) {
            review.setProduct(com.api.furniture.model.Product.builder().id(reviewRequest.getProductId()).build());
        }
        if (reviewRequest.getUserId() != null) {
            review.setUser_id(reviewRequest.getUserId());
        }
        if (reviewRequest.getRating() != null) {
            review.setRating(reviewRequest.getRating());
        }
        if (reviewRequest.getComment() != null) {
            review.setComment(reviewRequest.getComment());
        }
    }
}