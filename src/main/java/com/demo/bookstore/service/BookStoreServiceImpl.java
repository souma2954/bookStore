package com.demo.bookstore.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.demo.bookstore.model.Book;
@Service
public class BookStoreServiceImpl implements BookStoreService {
	
	static List<Book> bookList = new ArrayList<>();
	static{
		bookList.add(new Book(1,"Ramayana","Religion",12));
		bookList.add(new Book(2,"Mahabharata","Religion",2));
		bookList.add(new Book(3,"Wings Of Fire","Autobiography",6));
		bookList.add(new Book(4,"Red Rising","Fantasy",8));
		bookList.add(new Book(5,"Talking to dragons","Fantasy",10));
	}
	static int count = bookList.size(); 
	@Override
	public ResponseEntity<Book> saveBook(Book book) {
		Book newBookToBeAdded = new Book(count++,book.getTitle(),book.getGenre(),book.getBorrowCount());
		bookList.add(newBookToBeAdded);
		return ResponseEntity.status(201).body(newBookToBeAdded);
	}
	
	public List<Book> getBooks(){
		return bookList;
	}
	
	public List<Book> searchBooks(String title){
		return bookList.stream().filter(book->book.getTitle().contains(title)).collect(Collectors.toList());
	}
	
	public List<Book> getTopKMostBorrowedBooks(int limit){
		return bookList.stream().sorted(Comparator.comparingInt((Book book) -> book.getBorrowCount()).reversed())
				.limit(limit).collect(Collectors.toList());
		}
}
