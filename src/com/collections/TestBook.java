package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestBook {

	public static void main(String[] args) {
		Book b1 = new Book("It Ends With Us", "Colle	en Hoover", "9781501110368", 5);
		Book b2 = new Book("TO Kill a Mockingbird", "Harper Lee", "9780451524935", 4);
		Book b3 = new Book("1984", "George Orwell", "9780451524935", 6);
		Book b4 = new Book("Harry Potter and the SorcererStone", "J.K Rowling", "9780439708180", 10);
		Book b5 = new Book("The Lords of Rings", "J.R.R. Tolkien", "9780618640157", 6);

		List<Book> booklist = new ArrayList<>();
		booklist.add(b1);
		booklist.add(b2);
		booklist.add(b3);
		booklist.add(b4);
		booklist.add(b5);

		Comparator<Book> b = new Comparator<Book>() {

			@Override
			public int compare(Book o1, Book o2) {
				if (o1.getNoofcopies() < o2.getNoofcopies()) {
					return -1;
				} else if (o1.getNoofcopies() > o2.getNoofcopies()) {
					return 1;
				} else {
					return 0;
				}
			}
		};
		Collections.sort(booklist, b);
		for (Book bl : booklist) {
			System.out.println(bl);
		}
		
		
//		System.out.println();

//		System.out.println(booklist.get(2));
//		System.out.println(booklist.remove));

	}

}
