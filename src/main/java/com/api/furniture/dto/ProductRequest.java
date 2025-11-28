package com.api.furniture.dto;

import lombok.Data;

@Data
public class ProductRequest {
    private String name;
    private String description;
    private String sku;
    private Integer categoryId;
    private Double price;
    private Double costPrice;
    private Double weightKg;
    private Boolean isActive;
}