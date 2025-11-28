package com.api.furniture.dto;

import lombok.Builder;
import lombok.Value;
import java.time.LocalDateTime;

@Builder
@Value
public class ProductDimensionsResponse {
    private Integer id;
    private Integer productId;
    private Double lengthCm;
    private Double widthCm;
    private Double heightCm;
    private String dimensionUnit;
    private LocalDateTime createdAt;
}