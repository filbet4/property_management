package com.filbet.property_management_api.dto;
import lombok.*;
import java.util.List;

@Getter
@Builder
public class ErrorResponse {
    private int status;
    private String message;
    private List<ValidationError> errors;
}
