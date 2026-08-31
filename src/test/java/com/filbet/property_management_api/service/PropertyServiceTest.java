package com.filbet.property_management_api.service;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import com.filbet.property_management_api.entity.Property;
import com.filbet.property_management_api.repository.PropertyRepository;
import com.filbet.property_management_api.service.impl.PropertyServiceImpl;
import java.util.Optional;
import static org.mockito.Mockito.when;
import com.filbet.property_management_api.exception.PropertyNotFoundException;
import static org.junit.jupiter.api.Assertions.assertThrows;
import com.filbet.property_management_api.dto.UpdatePropertyRequest;
import com.filbet.property_management_api.dto.CreatePropertyRequest;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class PropertyServiceTest {
    @Mock
    private PropertyRepository propertyRepository;

    @InjectMocks
    private PropertyServiceImpl propertyService;

    @Test
    void shouldReturnPropertyWhenPropertyExists() {

        Property property = new Property();
        property.setId(1L);
        property.setTitle("Dom");

        when(propertyRepository.findById(1L))
                .thenReturn(Optional.of(property));

        Property result = propertyService.getById(1L);

        assertEquals(property, result);

        verify(propertyRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenPropertyDoesNotExist() {

        when(propertyRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                PropertyNotFoundException.class,
                () -> propertyService.getById(999L)
        );

        verify(propertyRepository).findById(999L);
    }

    @Test
    void shouldCreateProperty() {

        Property property = new Property();
        property.setTitle("Dom");

        CreatePropertyRequest request = new CreatePropertyRequest();
        request.setTitle("Dom");

        when(propertyRepository.save(any(Property.class)))
                .thenReturn(property);

        Property result = propertyService.create(request);

        assertEquals(property, result);

        verify(propertyRepository).save(any(Property.class));
    }

    @Test
    void shouldUpdatePropertyWhenPropertyExists() {

        Property property = new Property();
        property.setId(1L);
        property.setTitle("Stary");

        UpdatePropertyRequest request = new UpdatePropertyRequest();
        request.setTitle("Nowy");

        when(propertyRepository.findById(1L))
                .thenReturn(Optional.of(property));

        when(propertyRepository.save(any(Property.class)))
                .thenReturn(property);

        Property result = propertyService.update(1L, request);

        assertEquals("Nowy", result.getTitle());

        verify(propertyRepository).findById(1L);
        verify(propertyRepository).save(property);
    }

    @Test
    void shouldDeletePropertyWhenPropertyExists() {

        Property property = new Property();
        property.setId(1L);

        when(propertyRepository.findById(1L))
                .thenReturn(Optional.of(property));

        propertyService.delete(1L);

        verify(propertyRepository).findById(1L);
        verify(propertyRepository).delete(property);
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingProperty() {

        when(propertyRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                PropertyNotFoundException.class,
                () -> propertyService.update(1L, new UpdatePropertyRequest())
        );

        verify(propertyRepository).findById(1L);
    }
}

