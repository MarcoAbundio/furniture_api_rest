package com.api.furniture.mapper;

import com.api.furniture.model.Product;
import com.api.furniture.model.ProductDimensions;
import com.api.furniture.dto.ProductDimensionsRequest;
import com.api.furniture.dto.ProductDimensionsResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductDimensionsMapper {
    
    public ProductDimensionsResponse toResponse(ProductDimensions dimensions) {
        Integer productId = dimensions.getProduct() != null ? dimensions.getProduct().getId() : null;
        
        return ProductDimensionsResponse.builder()
                .id(dimensions.getId())
                .productId(productId)
                .lengthCm(dimensions.getLengthCm())
                .widthCm(dimensions.getWidthCm())
                .heightCm(dimensions.getHeightCm())
                .dimensionUnit(dimensions.getDimensionUnit())
                .createdAt(dimensions.getCreatedAt())
                .build();
    }
    
    public ProductDimensions toEntity(ProductDimensionsRequest dimensionsRequest) {
        ProductDimensions dimensions = new ProductDimensions();
        if (dimensionsRequest.getProductId() != null) {
            dimensions.setProduct(Product.builder().id(dimensionsRequest.getProductId()).build());
        }
        if (dimensionsRequest.getLengthCm() != null) {
            dimensions.setLengthCm(dimensionsRequest.getLengthCm());
        }
        if (dimensionsRequest.getWidthCm() != null) {
            dimensions.setWidthCm(dimensionsRequest.getWidthCm());
        }
        if (dimensionsRequest.getHeightCm() != null) {
            dimensions.setHeightCm(dimensionsRequest.getHeightCm());
        }
        if (dimensionsRequest.getDimensionUnit() != null) {
            dimensions.setDimensionUnit(dimensionsRequest.getDimensionUnit());
        }
        return dimensions;
    }
    
    public void copyToEntity(ProductDimensionsRequest dimensionsRequest, ProductDimensions dimensions) {
        if (dimensionsRequest.getProductId() != null) {
            dimensions.setProduct(Product.builder().id(dimensionsRequest.getProductId()).build());
        }
        if (dimensionsRequest.getLengthCm() != null) {
            dimensions.setLengthCm(dimensionsRequest.getLengthCm());
        }
        if (dimensionsRequest.getWidthCm() != null) {
            dimensions.setWidthCm(dimensionsRequest.getWidthCm());
        }
        if (dimensionsRequest.getHeightCm() != null) {
            dimensions.setHeightCm(dimensionsRequest.getHeightCm());
        }
        if (dimensionsRequest.getDimensionUnit() != null) {
            dimensions.setDimensionUnit(dimensionsRequest.getDimensionUnit());
        }
    }
}