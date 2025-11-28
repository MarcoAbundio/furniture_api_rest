package com.api.furniture.dto;

import lombok.Builder;
import lombok.Value;
import java.time.LocalDateTime;

@Builder
@Value
public class InventoryResponse {
    private Integer id;
    private Integer productId;
    private Integer quantityAvailable;
    private Integer minimumStockLevel;
    private LocalDateTime lastRestockedDate;
}