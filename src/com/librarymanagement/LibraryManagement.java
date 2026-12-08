package com.librarymanagement;

import java.util.Scanner;

public class LibraryManagement {

	public static void main(String[] args) {
		System.out.println("start using our app!!!!!!!!!!");
		Scanner scanner = new Scanner(System.in);
		LibraryService libraryService = new LibraryServiceImpl();
		boolean flag = true;
		while (flag) {
			System.out.println("1.Create book");
			System.out.println("2.Update book");
			System.out.println("3.Delete book");
			System.out.println("4.Find by book ID");
			System.out.println("5.display All books");
			System.out.println("6.EXIT");
			System.out.println("Choose any service btw(1-6)");
			int choice = scanner.nextInt();// 1 -6

			switch (choice) {
			case 1: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				System.out.println("enter book name");
				scanner.nextLine();
				String name = scanner.nextLine();
				System.out.println("enter book author");
				String aothor = scanner.nextLine();
				System.out.println("enter price");
				double price = scanner.nextDouble();
				System.out.println("enter year");
				int year = scanner.nextInt();

				BookModel book = new BookModel(bookId, name, aothor, price, year);
				libraryService.create(book);
				break;

			}
			case 2: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				System.out.println("enter book name");
				scanner.nextLine();
				String name = scanner.nextLine();
				System.out.println("enter book author");
				String aothor = scanner.nextLine();
				System.out.println("enter price");
				double price = scanner.nextDouble();
				System.out.println("enter year");
				int year = scanner.nextInt();

				libraryService.update(bookId, name, aothor, price, year);
				break;
			}
			case 3: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				libraryService.delete(bookId);
				break;
			}
			case 4: {
				System.out.println("enter book id");
				int bookId = scanner.nextInt();
				libraryService.findBookById(bookId);
				break;
			}
			case 5: {
				libraryService.findBookAll();
				break;
			}
			case 6: {
				System.out.println("Thanks for coming visit again");
				flag = false;
				break;
			}
			default:
				System.out.println("Invalid choice choose again");
				break;
			}
		}
	}

}
