package com.api.furniture.dto;

import lombok.Builder;
import lombok.Value;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@Value
public class ProductResponse {
    private Integer id;
    private String name;
    private String description;
    private String sku;
    private Integer categoryId;
    private Double price;
    private Double costPrice;
    private Double weightKg;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private Integer productDimensionId;
    private Integer productInventoryId;
    private List<Integer> imageIds;
}