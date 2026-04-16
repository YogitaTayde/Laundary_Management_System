package com.example.demo.globalexception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.demo.exception.AppException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(AppException.class)
	public ResponseEntity<String> handleAppException(AppException ex) {
		return new ResponseEntity<>(ex.getMessage(), ex.getStatus());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleGenericException() {
		return new ResponseEntity<>("Something went wrong", HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
