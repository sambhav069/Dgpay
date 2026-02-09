package com.example.Payment.Exception;

import com.example.Payment.dto.ApiResponse;
import com.example.Payment.dto.StatusResponse;
import jakarta.transaction.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ContentNotFoundException.class)
    public ResponseEntity<ApiResponse> handleContentNotFoundException(ContentNotFoundException ex){
        log.info("Invalid Merchant Exception: {}", ex.getMessage());
        return  ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.builder()
                        .status(new StatusResponse(ex.getMessage()))
                        .response(null)
                        .build());

    }

    @ExceptionHandler(InvalidMerchantException.class)
    public ResponseEntity<ApiResponse> invalidMErchantException(InvalidMerchantException ex){
        log.info("Invalid Merchant Exception: {}", ex.getMessage());
        return  ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.builder()
                        .status(new StatusResponse(ex.getMessage()))
                        .response(null)
                        .build());

    }

    @ExceptionHandler(InvalidDataException.class)
    public ResponseEntity<ApiResponse> InvalidDataException(InvalidDataException ex){
        //log.info("Invalid Merchant Exception: {}", ex.getMessage());
        return  ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.builder()
                        .status(new StatusResponse(ex.getMessage()))
                        .response(null)
                        .build());

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleGenericException(Exception ex){
        return  ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.builder()
                        .status(new StatusResponse(ex.getMessage()))
                        .response(null)
                        .build());

    }


}
