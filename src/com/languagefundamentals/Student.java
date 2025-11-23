package com.languagefundamentals;

public class Student {
	int id;
	String name;
	String course;

	Student() {
		System.out.println("no arg constructors is called");
		this.display();
		
	}
	Student(int id, String name, String course) {
		System.out.println("parameterised constructors is called");
		this.id = id;
		this.name = name;
		this.course = course;
		this.display();
	}

	public static void main(String[] args) {
		Student S = new Student();

		Student S1 = new Student(23, "Sindhu", "JFS");

		Student S2 = new Student(145, "Varun", "PFS");

		Student S3 = new Student(53, "Sahithi", "JFS");

		Student S4 = new Student(59, "Sruthi", "JFS");

		Student S5 = new Student(21, "Deepthi", "PFS");
		

	}
	
	void display() {
		System.out.println(id);
		System.out.println(name);
		System.out.println(course);
		System.out.println("---------------------");
	}

}
