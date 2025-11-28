package com.api.furniture.service.impl;

import com.api.furniture.dto.CategoryRequest;
import com.api.furniture.dto.CategoryResponse;
import com.api.furniture.mapper.CategoryMapper;
import com.api.furniture.model.Category;
import com.api.furniture.repository.CategoryRepository;
import com.api.furniture.service.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    @Override
    @Transactional
    public List<CategoryResponse> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<CategoryResponse> findAll(int page, int pageSize) {
        Pageable pageReq = PageRequest.of(page, pageSize);
        Page<Category> categories = repository.findAll(pageReq);
        return categories.getContent().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public CategoryResponse findById(Integer id) {
        Category category = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found: " + id));
        return mapper.toResponse(category);
    }

    @Override
    @Transactional
    public CategoryResponse create(CategoryRequest request) {
        Category category = mapper.toEntity(request);
        Category saved = repository.save(category);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public CategoryResponse update(Integer id, CategoryRequest request) {
        Category existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found: " + id));
        mapper.copyToEntity(request, existing);
        Category saved = repository.save(existing);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Category not found: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public CategoryResponse findByName(String name) {
        Category category = repository.findByName(name)
                .orElseThrow(() -> new EntityNotFoundException("Category not found with name: " + name));
        return mapper.toResponse(category);
    }

    @Override
    @Transactional
    public List<CategoryResponse> findAllActiveCategories() {
        return repository.findAllActiveCategories().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<CategoryResponse> findMainCategories() {
        return repository.findMainCategories().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<CategoryResponse> findSubcategoriesByParentId(Integer parentId) {
        return repository.findSubcategoriesByParentId(parentId).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<CategoryResponse> findByNameContaining(String name) {
        return repository.findByNameContaining(name).stream()
                .map(mapper::toResponse)
                .toList();
    }
}