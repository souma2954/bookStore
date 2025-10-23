package com.demo.bookstore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.demo.bookstore.exception.BookNotFoundException;
import com.demo.bookstore.model.Book;
import com.demo.bookstore.service.BookStoreService;

@Controller
@RequestMapping("/books")
public class BookStoreController {
	
	@Autowired
	private BookStoreService bookStoreService;
	@PostMapping
	public ResponseEntity<Book> saveBook(@RequestBody Book book){
		return bookStoreService.saveBook(book);
	}
	@GetMapping
	public @ResponseBody List<Book> getBooks(){
		return bookStoreService.getBooks();
	}
	
	@GetMapping("/search")
	public @ResponseBody ResponseEntity<List<Book>> searchBook(@RequestParam String title) throws BookNotFoundException{
		List<Book> bookList = bookStoreService.searchBooks(title.trim());
		if(bookList.size() == 0)throw new BookNotFoundException(title);
		else return ResponseEntity.ok(bookList);
		
	}
	
	@GetMapping("/recommendations")
	public @ResponseBody List<Book> getTopKMostBorrowedBooks(@RequestParam int limit){
		return bookStoreService.getTopKMostBorrowedBooks(limit);
		
	}
	
	

}

