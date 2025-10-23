package com.demo.bookstore.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.demo.bookstore.model.ErrorResponse;

@RestControllerAdvice
public class BookStoreExceptionHandler {
	
	 @ExceptionHandler(BookNotFoundException.class)
	    public ResponseEntity<ErrorResponse> handleBookNotFound(BookNotFoundException ex) {
	        ErrorResponse response = new ErrorResponse(ex.getMessage());
	        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	    }

}
