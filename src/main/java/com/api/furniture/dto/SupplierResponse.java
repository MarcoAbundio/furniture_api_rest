package com.api.furniture.dto;

import lombok.Builder;
import lombok.Value;

@Builder
@Value
public class SupplierResponse {
    private Integer id;
    private String name;
    private String contactEmail;
    private String contactPhone;
    private Boolean isActive;
}