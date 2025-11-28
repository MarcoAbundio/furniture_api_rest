package com.api.furniture.service.impl;

import com.api.furniture.dto.ProductReviewRequest;
import com.api.furniture.dto.ProductReviewResponse;
import com.api.furniture.mapper.ProductReviewMapper;
import com.api.furniture.model.ProductReview;
import com.api.furniture.repository.ProductReviewRepository;
import com.api.furniture.service.ProductReviewService;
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
public class ProductReviewServiceImpl implements ProductReviewService {
    private final ProductReviewRepository repository;
    private final ProductReviewMapper mapper;

    @Override
    @Transactional
    public List<ProductReviewResponse> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ProductReviewResponse> findAll(int page, int pageSize) {
        Pageable pageReq = PageRequest.of(page, pageSize);
        Page<ProductReview> reviews = repository.findAll(pageReq);
        return reviews.getContent().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ProductReviewResponse findById(Integer id) {
        ProductReview review = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product review not found: " + id));
        return mapper.toResponse(review);
    }

    @Override
    @Transactional
    public ProductReviewResponse create(ProductReviewRequest request) {
        ProductReview review = mapper.toEntity(request);
        review.setCreatedAt(java.time.LocalDateTime.now());
        ProductReview saved = repository.save(review);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public ProductReviewResponse update(Integer id, ProductReviewRequest request) {
        ProductReview existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product review not found: " + id));
        mapper.copyToEntity(request, existing);
        ProductReview saved = repository.save(existing);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Product review not found: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public List<ProductReviewResponse> findByProductId(Integer productId) {
        return repository.findByProductId(productId).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ProductReviewResponse> findByProductIdOrderByDateDesc(Integer productId) {
        return repository.findByProductIdOrderByDateDesc(productId).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public Double getAverageRatingByProductId(Integer productId) {
        return repository.getAverageRatingByProductId(productId);
    }

    @Override
    @Transactional
    public Long countByProductId(Integer productId) {
        return repository.countByProductId(productId);
    }

    @Override
    @Transactional
    public List<ProductReviewResponse> findByRatingGreaterThanEqual(Integer minRating) {
        return repository.findByRatingGreaterThanEqual(minRating).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<Object[]> findProductsWithAverageRatingAbove(Double minRating) {
        return repository.findProductsWithAverageRatingAbove(minRating);
    }
}