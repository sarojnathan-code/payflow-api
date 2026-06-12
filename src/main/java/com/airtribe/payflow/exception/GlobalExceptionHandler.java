package com.airtribe.payflow.exception;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.airtribe.payflow.entity.ErrorResponse;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(UserNotFoundException.class)
	  public ErrorResponse handleLearnerNotFoundException(UserNotFoundException ex) {
	    return new ErrorResponse(
	        HttpStatus.NOT_FOUND, ex.getMessage(), new Date().toInstant().toEpochMilli(), ex.getStackTrace().toString());
	  }
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	  public ResponseEntity handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
	    Map<String, String> errors = new HashMap<>();
	    exception.getBindingResult().getAllErrors().forEach(error -> {
	      String errorMessage = error.getDefaultMessage();
	      String fieldName = ((FieldError) error).getField();
	      errors.put(fieldName, errorMessage);
	    });

	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);

	  }

}
