package com.filbet.property_management_api.exception;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.List;
import java.util.ArrayList;
import com.filbet.property_management_api.dto.ValidationError;
import org.springframework.http.HttpStatus;
import com.filbet.property_management_api.dto.ErrorResponse;
@ControllerAdvice
public class GlobalExceptionHandler {
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ErrorResponse> handleValidationException(
                MethodArgumentNotValidException ex) {

                List<ValidationError> errors = new ArrayList<>();

                ex.getBindingResult()
                        .getFieldErrors()
                        .forEach(error ->
                                errors.add(
                                        new ValidationError(
                                                error.getField(),
                                                error.getDefaultMessage()
                                        )
                                ));

                ErrorResponse response = ErrorResponse.builder()
                        .status(HttpStatus.BAD_REQUEST.value())
                        .message("Validation failed")
                        .errors(errors)
                        .build();

                return ResponseEntity
                        .badRequest()
                        .body(response);
        }

        @ExceptionHandler(PropertyNotFoundException.class)
        public ResponseEntity<ErrorResponse> handlePropertyNotFoundException(
                PropertyNotFoundException ex) {

        ErrorResponse response = ErrorResponse.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .errors(List.of())
                .build();

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
        }
}

