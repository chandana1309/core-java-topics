package com.collections;

public class Book {

	@Override
	public String toString() {
		return "Book [title=" + title + ", author=" + author + ", isbnno=" + isbnno + ", noofcopies=" + noofcopies
				+ "]";
	}

	String 																										title;
	String author;
	String isbnno;
	int noofcopies;

	public Book(String title, String author, String string, int noofcopies) {
		super();
		this.title = title;
		this.author = author;
		this.isbnno = string;
		this.noofcopies = noofcopies;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getIsbnno() {
		return isbnno;
	}

	public void setIsbnno(String isbnno) {
		this.isbnno = isbnno;
	}

	public int getNoofcopies() {
		return noofcopies;
	}

	public void setNoofcopies(int noofcopies) {
		this.noofcopies = noofcopies;
	}

}
