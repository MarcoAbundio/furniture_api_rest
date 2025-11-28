package com.api.furniture.mapper;

import com.api.furniture.model.Category;
import com.api.furniture.model.Product;
import com.api.furniture.dto.ProductRequest;
import com.api.furniture.dto.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    
    public ProductResponse toResponse(Product product) {
        Integer categoryId = product.getCategory() != null ? product.getCategory().getId() : null;
        
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .sku(product.getSku())
                .categoryId(categoryId)
                .price(product.getPrice())
                .costPrice(product.getCostPrice())
                .weightKg(product.getWeightKg())
                .isActive(product.getIsActive())
                .createdAt(product.getCreatedAt())
                .productDimensionId(product.getDimensions().getId())
                .productInventoryId(product.getInventory().getId())
                .imageIds(product.getImages().stream().map(i -> i.getId()).toList())
                .build();
    }
    
    public Product toEntity(ProductRequest productRequest) {
        Product product = new Product();
        if (productRequest.getCategoryId() != null) {
            product.setCategory(Category.builder().id(productRequest.getCategoryId()).build());
        }
        if (productRequest.getName() != null) {
            product.setName(productRequest.getName());
        }
        if (productRequest.getDescription() != null) {
            product.setDescription(productRequest.getDescription());
        }
        if (productRequest.getSku() != null) {
            product.setSku(productRequest.getSku());
        }
        if (productRequest.getPrice() != null) {
            product.setPrice(productRequest.getPrice());
        }
        if (productRequest.getCostPrice() != null) {
            product.setCostPrice(productRequest.getCostPrice());
        }
        product.setWeightKg(productRequest.getWeightKg());
        product.setIsActive(productRequest.getIsActive());
        return product;
    }
    
    public void copyToEntity(ProductRequest productRequest, Product product) {
        if (productRequest.getCategoryId() != null) {
            product.setCategory(Category.builder().id(productRequest.getCategoryId()).build());
        }
        if (productRequest.getName() != null) {
            product.setName(productRequest.getName());
        }
        if (productRequest.getDescription() != null) {
            product.setDescription(productRequest.getDescription());
        }
        if (productRequest.getSku() != null) {
            product.setSku(productRequest.getSku());
        }
        if (productRequest.getPrice() != null) {
            product.setPrice(productRequest.getPrice());
        }
        if (productRequest.getCostPrice() != null) {
            product.setCostPrice(productRequest.getCostPrice());
        }
        if (productRequest.getWeightKg() != null) {
            product.setWeightKg(productRequest.getWeightKg());
        }
        if (productRequest.getIsActive() != null) {
            product.setIsActive(productRequest.getIsActive());
        }
    }
}