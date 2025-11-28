package com.api.furniture.mapper;

import com.api.furniture.model.Category;
import com.api.furniture.dto.CategoryRequest;
import com.api.furniture.dto.CategoryResponse;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
    
    public CategoryResponse toResponse(Category category) {
        Integer parentId = category.getParent() != null ? category.getParent().getId() : null;
        
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .parentId(parentId)
                .isActive(category.getIsActive())
                .product_ids(category.getProducts().stream().map(p -> p.getId()).toList())
                .subcategory_ids(category.getSubcategories().stream().map(sc -> sc.getId()).toList())
                .build();
    }
    
    public Category toEntity(CategoryRequest categoryRequest) {
        Category category = new Category();
        category.setParent(categoryRequest.getParentId() != null ? Category.builder().id(categoryRequest.getParentId()).build() : null);
        category.setName(categoryRequest.getName());
        category.setDescription(categoryRequest.getDescription());
        if (categoryRequest.getParentId() != null) {
            category.setParent(Category.builder().id(categoryRequest.getParentId()).build());
        }
        category.setIsActive(categoryRequest.getIsActive());
        return category;
    }
    
    public void copyToEntity(CategoryRequest categoryRequest, Category category) {
        if (categoryRequest.getParentId() != null) {
            category.setParent(Category.builder().id(categoryRequest.getParentId()).build());
        }
        if (categoryRequest.getName() != null) {
            category.setName(categoryRequest.getName());
        }
        if (categoryRequest.getDescription() != null) {
            category.setDescription(categoryRequest.getDescription());
        }
        if (categoryRequest.getIsActive() != null) {
            category.setIsActive(categoryRequest.getIsActive());
        }
    }
}