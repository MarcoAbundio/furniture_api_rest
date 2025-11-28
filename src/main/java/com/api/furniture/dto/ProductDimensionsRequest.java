package com.api.furniture.dto;

import lombok.Data;

@Data
public class ProductDimensionsRequest {
    private Integer productId;
    private Double lengthCm;
    private Double widthCm;
    private Double heightCm;
    private String dimensionUnit;
}