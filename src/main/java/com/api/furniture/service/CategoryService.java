package com.api.furniture.service;

import com.api.furniture.dto.CategoryRequest;
import com.api.furniture.dto.CategoryResponse;
import java.util.List;

public interface CategoryService {
    List<CategoryResponse> findAll();
    List<CategoryResponse> findAll(int page, int pageSize);
    CategoryResponse findById(Integer id);
    CategoryResponse create(CategoryRequest request);
    CategoryResponse update(Integer id, CategoryRequest request);
    void delete(Integer id);
    
    // Métodos personalizados
    CategoryResponse findByName(String name);
    List<CategoryResponse> findAllActiveCategories();
    List<CategoryResponse> findMainCategories();
    List<CategoryResponse> findSubcategoriesByParentId(Integer parentId);
    List<CategoryResponse> findByNameContaining(String name);
}