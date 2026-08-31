package com.filbet.property_management_api.dto;
import lombok.*;

@Getter
@AllArgsConstructor
public class ValidationError {
    private String field;

    private String message;
}
