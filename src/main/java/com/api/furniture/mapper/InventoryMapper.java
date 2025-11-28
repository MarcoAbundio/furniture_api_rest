package com.api.furniture.mapper;

import com.api.furniture.model.Inventory;
import com.api.furniture.model.Product;
import com.api.furniture.dto.InventoryRequest;
import com.api.furniture.dto.InventoryResponse;
import org.springframework.stereotype.Component;

@Component
public class InventoryMapper {
    
    public InventoryResponse toResponse(Inventory inventory) {
        Integer productId = inventory.getProduct() != null ? inventory.getProduct().getId() : null;
        
        return InventoryResponse.builder()
                .id(inventory.getId())
                .productId(productId)
                .quantityAvailable(inventory.getQuantityAvailable())
                .minimumStockLevel(inventory.getMinimumStockLevel())
                .lastRestockedDate(inventory.getLastRestockedDate())
                .build();
    }
    
    public Inventory toEntity(InventoryRequest inventoryRequest) {
        Inventory inventory = new Inventory();
        if (inventoryRequest.getProductId() != null) {
            inventory.setProduct(Product.builder().id(inventoryRequest.getProductId()).build());
        }
        inventory.setQuantityAvailable(inventoryRequest.getQuantityAvailable());
        inventory.setMinimumStockLevel(inventoryRequest.getMinimumStockLevel());
        return inventory;
    }
    
    public void copyToEntity(InventoryRequest inventoryRequest, Inventory inventory) {
        if (inventoryRequest.getProductId() != null) {
            inventory.setProduct(Product.builder().id(inventoryRequest.getProductId()).build());
        }
        if (inventoryRequest.getQuantityAvailable() != null) {
            inventory.setQuantityAvailable(inventoryRequest.getQuantityAvailable());
        }
        if (inventoryRequest.getMinimumStockLevel() != null) {
            inventory.setMinimumStockLevel(inventoryRequest.getMinimumStockLevel());
        }
    }
}