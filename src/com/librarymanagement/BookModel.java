package com.librarymanagement;

public class BookModel {
	private int bookId;
	private String bookName;
	private String author;
	private double price;
	private int year;

	public void BookModel() {
		System.out.println("Book [bookId=" + bookId + ", bookName=" + bookName + ", author=" + author + ", price="
				+ price + ", year=" + year + "]");

	}

	public BookModel(int bookId, String bookName, String author, double price, int year) {
		this.bookId = bookId;
		this.bookName = bookName;
		this.author = author;
		this.price = price;
		this.year = year;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

}
