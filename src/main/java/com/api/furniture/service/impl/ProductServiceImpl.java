package com.api.furniture.service.impl;

import com.api.furniture.dto.ProductRequest;
import com.api.furniture.dto.ProductResponse;
import com.api.furniture.mapper.ProductMapper;
import com.api.furniture.model.Product;
import com.api.furniture.repository.ProductRepository;
import com.api.furniture.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repository;
    private final ProductMapper mapper;

    @Override
    @Transactional
    public List<ProductResponse> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ProductResponse> findAll(int page, int pageSize) {
        //Pageable pageReq = PageRequest.of(page, pageSize);
        List<Product> products = repository.findAll();
        int start = Math.min(page * pageSize, products.size());
        int end = Math.min(start + pageSize, products.size());
        List<Product> paginatedProducts = products.subList(start, end);
        return paginatedProducts.stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ProductResponse findById(Integer id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + id));
        return mapper.toResponse(product);
    }

    @Override
    @Transactional
    public ProductResponse create(ProductRequest request) {
        Product product = mapper.toEntity(request);
        Product saved = repository.save(product);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public ProductResponse update(Integer id, ProductRequest request) {
        Product existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + id));
        mapper.copyToEntity(request, existing);
        Product saved = repository.save(existing);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Product not found: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public ProductResponse findBySku(String sku) {
        Product product = repository.findBySku(sku)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with SKU: " + sku));
        return mapper.toResponse(product);
    }

    @Override
    @Transactional
    public List<ProductResponse> findAllActiveProducts() {
        return repository.findAllActiveProducts().stream()
                .map(mapper::toResponse)
                .toList();
    }

    // @Override
    // public List<ProductResponse> findAllActiveProducts(int page, int pageSize) {
    //     //Pageable pageReq = PageRequest.of(page, pageSize);
    //     List<Product> activeProducts = repository.findAllActiveProducts();
    //     // Implementación básica de paginación manual para consultas personalizadas
    //     int start = page * pageSize;
    //     int end = Math.min(start + pageSize, activeProducts.size());
    //     List<Product> paginatedProducts = activeProducts.subList(start, end);
        
    //     return paginatedProducts.stream()
    //             .map(mapper::toResponse)
    //             .toList();
    // }

    @Override
    @Transactional
    public List<ProductResponse> findByCategoryId(Integer categoryId) {
        return repository.findByCategoryId(categoryId).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ProductResponse> findByNameContaining(String name) {
        return repository.findByNameContaining(name).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ProductResponse> findByPriceRange(Double minPrice, Double maxPrice) {
        return repository.findByPriceRange(minPrice, maxPrice).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<ProductResponse> findByCategoryIds(List<Integer> categoryIds) {
        return repository.findByCategoryIds(categoryIds).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public Long countActiveProducts() {
        return repository.countActiveProducts();
    }
}