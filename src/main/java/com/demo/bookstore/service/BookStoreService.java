package com.demo.bookstore.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.demo.bookstore.model.Book;


public interface BookStoreService {
	
	ResponseEntity<Book> saveBook(Book book);
	List<Book> getBooks();
	List<Book> searchBooks(String title);
	List<Book> getTopKMostBorrowedBooks(int limit);

}
