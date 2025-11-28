package com.api.furniture.dto;

import lombok.Data;

@Data
public class SupplierRequest {
    private String name;
    private String contactEmail;
    private String contactPhone;
    private Boolean isActive;
}