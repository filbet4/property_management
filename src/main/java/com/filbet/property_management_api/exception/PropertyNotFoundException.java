package com.filbet.property_management_api.exception;

public class PropertyNotFoundException extends RuntimeException{
    public PropertyNotFoundException(Long id) {
        super("Property with id " + id + " not found");
    }    
}
