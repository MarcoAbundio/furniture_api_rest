package com.api.furniture.dto;

import lombok.Data;

@Data
public class CategoryRequest {
    private String name;
    private String description;
    private Integer parentId;
    private Boolean isActive;
}