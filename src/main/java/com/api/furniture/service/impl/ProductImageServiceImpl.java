package com.api.furniture.service.impl;

import com.api.furniture.dto.ProductImageRequest;
import com.api.furniture.dto.ProductImageResponse;
import com.api.furniture.mapper.ProductImageMapper;
import com.api.furniture.model.ProductImage;
import com.api.furniture.repository.ProductImageRepository;
import com.api.furniture.service.ProductImageService;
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
public class ProductImageServiceImpl implements ProductImageService {
    private final ProductImageRepository repository;
    private final ProductImageMapper mapper;

    @Override
    @Transactional
    public List<ProductImageResponse> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ProductImageResponse> findAll(int page, int pageSize) {
        Pageable pageReq = PageRequest.of(page, pageSize);
        Page<ProductImage> images = repository.findAll(pageReq);
        return images.getContent().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ProductImageResponse findById(Integer id) {
        ProductImage image = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product image not found: " + id));
        return mapper.toResponse(image);
    }

    @Override
    @Transactional
    public ProductImageResponse create(ProductImageRequest request) {
        ProductImage image = mapper.toEntity(request);
        ProductImage saved = repository.save(image);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public ProductImageResponse update(Integer id, ProductImageRequest request) {
        ProductImage existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product image not found: " + id));
        mapper.copyToEntity(request, existing);
        ProductImage saved = repository.save(existing);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Product image not found: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public List<ProductImageResponse> findByProductId(Integer productId) {
        return repository.findByProductId(productId).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ProductImageResponse> findByProductIdOrderByDisplayOrder(Integer productId) {
        return repository.findByProductIdOrderByDisplayOrder(productId).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ProductImageResponse findPrimaryImageByProductId(Integer productId) {
        ProductImage image = repository.findPrimaryImageByProductId(productId)
                .orElseThrow(() -> new EntityNotFoundException("Primary image not found for product: " + productId));
        return mapper.toResponse(image);
    }

    @Override
    @Transactional
    public Long countByProductId(Integer productId) {
        return repository.countByProductId(productId);
    }

    @Override
    @Transactional
    public void deleteByProductId(Integer productId) {
        repository.deleteByProductId(productId);
    }
}