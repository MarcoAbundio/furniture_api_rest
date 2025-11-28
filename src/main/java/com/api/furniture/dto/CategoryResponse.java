package com.api.furniture.dto;

import java.util.List;

import lombok.Builder;
import lombok.Value;

@Builder
@Value
public class CategoryResponse {
    private Integer id;
    private String name;
    private String description;
    private Integer parentId;
    private Boolean isActive;
    private List<Integer> product_ids;
    private List<Integer> subcategory_ids;
}