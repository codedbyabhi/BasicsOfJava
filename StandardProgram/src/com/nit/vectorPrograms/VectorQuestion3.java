package com.nit.vectorPrograms;

import java.util.Scanner;
import java.util.Vector;

public class VectorQuestion3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Vector<Book> v = new Vector<>();
		System.out.println("Enter number of Books ..");
		
		int n = sc.nextInt();
		
		for (int i = 1; i <= n; i++) {
			System.out.println("Enter bookId , title , and author of Book : " + i);
			int bookId = sc.nextInt();
			sc.nextLine();
			String title = sc.nextLine();
			String author = sc.nextLine();
			v.add(new Book(bookId, title, author));
		}
		
		System.out.println("Enter bookId to borrow : ");
		int borrowId = sc.nextInt();
		boolean isBookFound = false;
		
		for (Book b : v) {
			if (b.bookId == borrowId) {
				if (b.available) {
					System.out.println("Book borrowed successfully .... ");
					b.borrowBook();
					isBookFound = true;
				} else {
					System.out.println("Book is already borrowed ....");
				}
			}
		}
		
		if (isBookFound == false) {
			System.out.println("Book not Found ..");
		}
		
		for (Book b : v) {
			b.displayBook();
		}
	}
}

class Book {
	public int bookId;
	public String title;
	public String author;
	public boolean available = true;

	public Book(int bookId, String title, String author) {
		this.bookId = bookId;
		this.title = title;
		this.author = author;
	}

	public boolean borrowBook() {
		if (available) {
			available = false;
			return true;
		} 
		else {
			return false;
		}
	}

	public void displayBook() {
		System.out.println("BookId : " + bookId);
		System.out.println("Book Title : " + title);
		System.out.println("Book Author: " + author);
		System.out.println("Is Book Available  : " + available);
	}

}
