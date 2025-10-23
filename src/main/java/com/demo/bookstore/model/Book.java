package com.demo.bookstore.model;

public class Book {
	
	private int id;
	private String title;
	private String genre;
	private int borrowCount;
	
	public Book(int id, String title, String genre, int borrowCount) {
		super();
		this.id = id;
		this.title = title;
		this.genre = genre;
		this.borrowCount = borrowCount;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public int getBorrowCount() {
		return borrowCount;
	}
	public void setBorrowCount(int borrowCount) {
		this.borrowCount = borrowCount;
	}
	
	
	

}
