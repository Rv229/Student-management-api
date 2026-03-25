package com.example.NewProject1.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExpHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse>resourceNotFound( ResourceNotFoundException res){
        String message =res.getMessage();
        ApiResponse respo =new ApiResponse(message, false);
        return new ResponseEntity<>(respo, HttpStatus.NOT_FOUND);
        
    }

    
}
