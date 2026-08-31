package com.filbet.property_management_api.dto;
import lombok.Getter;
import lombok.Builder;

import java.math.BigDecimal;

@Getter
@Builder
public class PropertyResponse {
    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private Double area;
    private Integer rooms;
    private Integer floor;
    private Integer yearBuilt;
    private Boolean available;
}
