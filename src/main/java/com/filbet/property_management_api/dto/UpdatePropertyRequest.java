package com.filbet.property_management_api.dto;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;

@Getter
@Setter
@NoArgsConstructor
public class UpdatePropertyRequest {
    @NotBlank
    private String title;

    @NotBlank
    private String description;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotNull
    @Positive
    private Double area;

    @NotNull
    @Positive
    private Integer rooms;

    private Integer floor;

    @Positive
    private Integer yearBuilt;

    @NotNull
    private Boolean available;
}
