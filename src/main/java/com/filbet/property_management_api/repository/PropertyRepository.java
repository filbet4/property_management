package com.filbet.property_management_api.repository;
import com.filbet.property_management_api.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyRepository extends JpaRepository<Property, Long> {
    
}
