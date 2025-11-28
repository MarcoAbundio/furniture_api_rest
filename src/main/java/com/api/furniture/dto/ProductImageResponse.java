package com.api.furniture.dto;

import lombok.Builder;
import lombok.Value;

@Builder
@Value
public class ProductImageResponse {
    private Integer id;
    private Integer productId;
    private String imageUrl;
    private String altText;
    private Integer displayOrder;
}