package com.api.furniture.service;

import com.api.furniture.dto.InventoryRequest;
import com.api.furniture.dto.InventoryResponse;
import java.util.List;

public interface InventoryService {
    List<InventoryResponse> findAll();
    List<InventoryResponse> findAll(int page, int pageSize);
    InventoryResponse findById(Integer id);
    InventoryResponse create(InventoryRequest request);
    InventoryResponse update(Integer id, InventoryRequest request);
    void delete(Integer id);
    
    // Métodos personalizados
    InventoryResponse findByProductId(Integer productId);
    List<InventoryResponse> findLowStockItems();
    List<InventoryResponse> findOutOfStockItems();
    List<InventoryResponse> findByProductIds(List<Integer> productIds);
    List<InventoryResponse> findAvailableStock();
    void decreaseStock(Integer productId, Integer quantity);
}