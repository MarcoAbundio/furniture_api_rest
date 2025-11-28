package com.api.furniture.dto;

import lombok.Data;

@Data
public class InventoryRequest {
    private Integer productId;
    private Integer quantityAvailable;
    private Integer minimumStockLevel;
}