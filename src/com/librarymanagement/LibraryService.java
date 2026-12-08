package com.librarymanagement;

public interface LibraryService {

	public void create(BookModel Book);

	public void update(int bookId, String bookName, String author, double price, int year);

	public void delete(int bookId);

	public void findBookById(int bookId);

	public void findBookAll();

}
