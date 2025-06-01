package com.uncia.blog.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.uncia.blog.payloads.ApiResponse;

/*
 * ==============================
 * GlobalExceptionHandler.java
 * ==============================
 
 * Purpose:
 * This class handles exceptions globally across the REST controllers in the application.
 * Instead of handling exceptions inside every controller manually, we centralize the
 * exception logic here.
 
 * Annotations:
 * - @RestControllerAdvice: Used for REST APIs. It combines @ControllerAdvice + @ResponseBody.
 *   It allows you to handle exceptions across the whole application in one global handling component.
 *   (If working with traditional web apps that return views, use @ControllerAdvice instead.)
 
 * Usage:
 * - When a "ResourseNotFoundException" is thrown from any controller, this handler will catch it
 *   and return a custom response with HTTP status 404 (Not Found).
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

    // This method will handle ResourseNotFoundException thrown in any REST controller
    @ExceptionHandler(ResourseNotFoundException.class)
    public ResponseEntity<ApiResponse> resourceNotFoundException(ResourseNotFoundException ex) {
    	
        // Extract message from exception
        String message = ex.getMessage();
        
        // Create a custom API response payload
        ApiResponse apiResponse = new ApiResponse(message, false);
        
        // Return response with 404 Not Found status
        return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handlerMethodArgumentNotValidException (MethodArgumentNotValidException ex){
    	Map<String, String> resp = new HashMap <>();
    	
    	ex.getBindingResult().getAllErrors().forEach((error) ->{
    		String fieldName = ((FieldError)error).getField();
    		String message = error.getDefaultMessage();
    		resp.put(fieldName, message);
    	});
		return new ResponseEntity<Map<String,String>>(resp,HttpStatus.BAD_REQUEST);
    } 
}
