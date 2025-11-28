package com.api.furniture.dto;

import lombok.Data;

@Data
public class ProductImageRequest {
    private Integer productId;
    private String imageUrl;
    private String altText;
    private Integer displayOrder;
}