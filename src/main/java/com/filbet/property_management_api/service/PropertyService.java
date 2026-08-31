package com.filbet.property_management_api.service;
import com.filbet.property_management_api.entity.Property;
import com.filbet.property_management_api.dto.CreatePropertyRequest;
import com.filbet.property_management_api.dto.UpdatePropertyRequest;
import java.util.List;

public interface PropertyService {
    Property create(CreatePropertyRequest request);
    List<Property> getAll();

    Property getById(Long id);

    Property update(Long id, UpdatePropertyRequest request);

    void delete(Long id);
}
