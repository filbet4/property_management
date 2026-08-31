package com.filbet.property_management_api.service.impl;
import com.filbet.property_management_api.service.PropertyService;
import com.filbet.property_management_api.entity.Property;
import com.filbet.property_management_api.repository.PropertyRepository;
import com.filbet.property_management_api.dto.CreatePropertyRequest;
import com.filbet.property_management_api.dto.UpdatePropertyRequest;
import com.filbet.property_management_api.exception.PropertyNotFoundException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class PropertyServiceImpl implements PropertyService{
    private final PropertyRepository propertyRepository;

    @Override
    public Property create(CreatePropertyRequest request) {
        Property property = new Property();
        property.setTitle(request.getTitle());
        property.setDescription(request.getDescription()); 
        property.setPrice(request.getPrice());
        property.setArea(request.getArea());
        property.setRooms(request.getRooms());
        property.setFloor(request.getFloor());
        property.setYearBuilt(request.getYearBuilt());
        property.setAvailable(request.getAvailable());

        return propertyRepository.save(property);
    }

    @Override
    public List<Property> getAll() {
        return propertyRepository.findAll();
    }

    @Override
    public Property getById(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new PropertyNotFoundException(id));
    }

    @Override
    public Property update(Long id, UpdatePropertyRequest request) {
        Property existingProperty = propertyRepository.findById(id)
                .orElseThrow(() -> new PropertyNotFoundException(id));

        existingProperty.setTitle(request.getTitle());
        existingProperty.setDescription(request.getDescription());
        existingProperty.setPrice(request.getPrice());
        existingProperty.setArea(request.getArea());
        existingProperty.setRooms(request.getRooms());
        existingProperty.setFloor(request.getFloor());
        existingProperty.setYearBuilt(request.getYearBuilt());
        existingProperty.setAvailable(request.getAvailable());

        return propertyRepository.save(existingProperty);
    }

    @Override
    public void delete(Long id) {

        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new PropertyNotFoundException(id));

        propertyRepository.delete(property);
    }
}
