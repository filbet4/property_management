package com.filbet.property_management_api.mapper;
import com.filbet.property_management_api.dto.PropertyResponse;
import com.filbet.property_management_api.entity.Property;
import org.springframework.stereotype.Component;

@Component
public class PropertyMapper {

    public PropertyResponse toResponse(Property property) {

        return PropertyResponse.builder()
                .id(property.getId())
                .title(property.getTitle())
                .description(property.getDescription())
                .price(property.getPrice())
                .area(property.getArea())
                .rooms(property.getRooms())
                .floor(property.getFloor())
                .yearBuilt(property.getYearBuilt())
                .available(property.getAvailable())
                .build();
        }
}
