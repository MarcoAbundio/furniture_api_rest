package com.api.furniture.service.impl;

import com.api.furniture.dto.InventoryRequest;
import com.api.furniture.dto.InventoryResponse;
import com.api.furniture.mapper.InventoryMapper;
import com.api.furniture.model.Inventory;
import com.api.furniture.repository.InventoryRepository;
import com.api.furniture.service.InventoryService;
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
public class InventoryServiceImpl implements InventoryService {
    private final InventoryRepository repository;
    private final InventoryMapper mapper;

    @Override
    @Transactional
    public List<InventoryResponse> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<InventoryResponse> findAll(int page, int pageSize) {
        Pageable pageReq = PageRequest.of(page, pageSize);
        Page<Inventory> inventory = repository.findAll(pageReq);
        return inventory.getContent().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public InventoryResponse findById(Integer id) {
        Inventory inventory = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inventory not found: " + id));
        return mapper.toResponse(inventory);
    }

    @Override
    @Transactional
    public InventoryResponse create(InventoryRequest request) {
        Inventory inventory = mapper.toEntity(request);
        Inventory saved = repository.save(inventory);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public InventoryResponse update(Integer id, InventoryRequest request) {
        Inventory existing = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inventory not found: " + id));
        mapper.copyToEntity(request, existing);
        Inventory saved = repository.save(existing);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Inventory not found: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public InventoryResponse findByProductId(Integer productId) {
        Inventory inventory = repository.findByProductId(productId)
                .orElseThrow(() -> new EntityNotFoundException("Inventory not found for product: " + productId));
        return mapper.toResponse(inventory);
    }

    @Override
    @Transactional
    public List<InventoryResponse> findLowStockItems() {
        return repository.findLowStockItems().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<InventoryResponse> findOutOfStockItems() {
        return repository.findOutOfStockItems().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<InventoryResponse> findByProductIds(List<Integer> productIds) {
        return repository.findByProductIds(productIds).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<InventoryResponse> findAvailableStock() {
        return repository.findAvailableStock().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void decreaseStock(Integer productId, Integer quantity) {
        Inventory inventory = repository.findByProductId(productId)
                .orElseThrow(() -> new EntityNotFoundException("Inventory not found for product: " + productId));
        
        if (inventory.getQuantityAvailable() < quantity) {
            throw new IllegalArgumentException("Insufficient stock for product: " + productId);
        }
        
        inventory.setQuantityAvailable(inventory.getQuantityAvailable() - quantity);
        repository.save(inventory);
    }
}