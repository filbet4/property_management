package com.filbet.property_management_api.controller;
import com.filbet.property_management_api.service.PropertyService;
import com.filbet.property_management_api.entity.Property;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import com.filbet.property_management_api.dto.CreatePropertyRequest;
import com.filbet.property_management_api.dto.UpdatePropertyRequest;
import com.filbet.property_management_api.dto.PropertyResponse;
import com.filbet.property_management_api.mapper.PropertyMapper;
import java.util.List;
import java.util.ArrayList;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
@RestController
@RequestMapping("/properties")
@RequiredArgsConstructor
@Tag(
    name = "Properties",
    description = "Endpoints for managing properties"
)
public class PropertyController {
    private final PropertyService propertyService;
    private final PropertyMapper propertyMapper;
    @ApiResponses({
    @ApiResponse(responseCode = "201", description = "Property created"),
    @ApiResponse(responseCode = "400", description = "Validation failed")
    })
    @Operation(
        summary = "Create property",
        description = "Creates a new property."
    )
    @PostMapping
    public ResponseEntity<PropertyResponse> create(
            @Valid @RequestBody CreatePropertyRequest request) {

        Property property = propertyService.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(propertyMapper.toResponse(property));
    }
    @Operation(
        summary = "Get property by ID",
        description = "Returns a single property based on its ID."
    )
    @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Property found"),
    @ApiResponse(responseCode = "404", description = "Property not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<PropertyResponse> getById(@PathVariable Long id) {

        Property property = propertyService.getById(id);

        return ResponseEntity.ok(
                propertyMapper.toResponse(property)
        );
    }

    @Operation(
        summary = "Get all properties",
        description = "Returns a list of all properties."
    )
    @GetMapping
    public ResponseEntity<List<PropertyResponse>> getAll() {

        List<Property> properties = propertyService.getAll();
        List<PropertyResponse> responses = new ArrayList<>();

        for (Property property : properties) {
            responses.add(propertyMapper.toResponse(property));
        }

        return ResponseEntity.ok(responses);
    }
    @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Property updated"),
    @ApiResponse(responseCode = "400", description = "Validation failed"),
    @ApiResponse(responseCode = "404", description = "Property not found")
    })
    @Operation(
        summary = "Update property",
        description = "Updates an existing property."
    )
    @PutMapping("/{id}")
    public ResponseEntity<PropertyResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePropertyRequest request) {

        Property property = propertyService.update(id, request);

        return ResponseEntity.ok(
                propertyMapper.toResponse(property)
        );
    }
    @ApiResponses({
    @ApiResponse(responseCode = "204", description = "Property deleted"),
    @ApiResponse(responseCode = "404", description = "Property not found")
    })
    @Operation(
        summary = "Delete property",
        description = "Deletes a property by its ID."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        propertyService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
