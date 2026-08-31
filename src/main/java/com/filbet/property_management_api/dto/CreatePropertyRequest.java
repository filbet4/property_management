package com.filbet.property_management_api.dto;
import java.math.BigDecimal;
import jakarta.validation.constraints.*;
import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
@Getter
@Setter
@NoArgsConstructor
public class CreatePropertyRequest {
    @Schema(
        description = "Property title",
        example = "Modern apartment in Warsaw"
    )
    @NotBlank
    private String title;

    @Schema(
        description = "Property description",
        example = "Apartment with balcony and garage"
    )
    @NotBlank
    private String description;

    @Schema(
        description = "Property price",
        example = "750000"
    )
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
