package com.api.furniture.mapper;

import com.api.furniture.model.Product;
import com.api.furniture.model.ProductImage;
import com.api.furniture.dto.ProductImageRequest;
import com.api.furniture.dto.ProductImageResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductImageMapper {
    
    public ProductImageResponse toResponse(ProductImage image) {
        Integer productId = image.getProduct() != null ? image.getProduct().getId() : null;
        
        return ProductImageResponse.builder()
                .id(image.getId())
                .productId(productId)
                .imageUrl(image.getImageUrl())
                .altText(image.getAltText())
                .displayOrder(image.getDisplayOrder())
                .build();
    }
    
    public ProductImage toEntity(ProductImageRequest imageRequest) {
        ProductImage image = new ProductImage();
        if (imageRequest.getProductId() != null) {
            image.setProduct(Product.builder().id(imageRequest.getProductId()).build());
        }
        if (imageRequest.getImageUrl() != null) {
            image.setImageUrl(imageRequest.getImageUrl());
        }
        if (imageRequest.getAltText() != null) {
            image.setAltText(imageRequest.getAltText());
        }
        if (imageRequest.getDisplayOrder() != null) {
            image.setDisplayOrder(imageRequest.getDisplayOrder());
        }
        return image;
    }
    
    public void copyToEntity(ProductImageRequest imageRequest, ProductImage image) {
        if (imageRequest.getProductId() != null) {
            image.setProduct(Product.builder().id(imageRequest.getProductId()).build());
        }
        if (imageRequest.getImageUrl() != null) {
            image.setImageUrl(imageRequest.getImageUrl());
        }
        if (imageRequest.getAltText() != null) {
            image.setAltText(imageRequest.getAltText());
        }
        if (imageRequest.getDisplayOrder() != null) {
            image.setDisplayOrder(imageRequest.getDisplayOrder());
        }
    }
}