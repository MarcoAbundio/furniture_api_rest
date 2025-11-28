package com.api.furniture.service.impl;

import com.api.furniture.dto.ProductDimensionsRequest;
import com.api.furniture.dto.ProductDimensionsResponse;
import com.api.furniture.mapper.ProductDimensionsMapper;
import com.api.furniture.model.ProductDimensions;
import com.api.furniture.repository.ProductDimensionsRepository;
import com.api.furniture.service.ProductDimensionsService;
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
public class ProductDimensionsServiceImpl implements ProductDimensionsService {
    private final ProductDimensionsRepository repository;
    private final ProductDimensionsMapper mapper;

    @Override
    @Transactional
    public List<ProductDimensionsResponse> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ProductDimensionsResponse> findAll(int page, int pageSize) {
        Pageable pageReq = PageRequest.of(page, pageSize);
        Page<ProductDimensions> dimensions = repository.findAll(pageReq);
        return dimensions.getContent().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ProductDimensionsResponse findById(Integer id) {
        ProductDimensions dimensions = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product dimensions not found: " + id));
        return mapper.toResponse(dimensions);
    }

    @Override
    @Transactional
    public ProductDimensionsResponse create(ProductDimensionsRequest request) {
        ProductDimensions dimensions = mapper.toEntity(request);
        ProductDimensions saved = repository.save(dimensions);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public ProductDimensionsResponse update(Integer id, ProductDimensionsRequest request) {
        ProductDimensions existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product dimensions not found: " + id));
        mapper.copyToEntity(request, existing);
        ProductDimensions saved = repository.save(existing);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Product dimensions not found: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public ProductDimensionsResponse findByProductId(Integer productId) {
        ProductDimensions dimensions = repository.findByProductId(productId)
                .orElseThrow(() -> new EntityNotFoundException("Dimensions not found for product: " + productId));
        return mapper.toResponse(dimensions);
    }

    @Override
    @Transactional
    public List<ProductDimensionsResponse> findByProductIds(List<Integer> productIds) {
        return repository.findByProductIds(productIds).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ProductDimensionsResponse> findByDimensionsRange(Double minLength, Double maxLength, 
                                                               Double minWidth, Double maxWidth, 
                                                               Double minHeight, Double maxHeight) {
        return repository.findByDimensionsRange(minLength, maxLength, minWidth, maxWidth, minHeight, maxHeight)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}