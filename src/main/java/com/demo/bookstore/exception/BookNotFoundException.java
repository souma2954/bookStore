package com.demo.bookstore.exception;

public class BookNotFoundException extends RuntimeException{
	
	private static final long serialVersionUID = 1L;
	private String message;
	public BookNotFoundException(String title) {
		setMessage("No Book Found for title "+title);
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
}
