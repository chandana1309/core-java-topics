package com.languagefundamentals;

public class Employee1 {
	int id;
	String name;

	Employee1() {
//		this(101,"Sindhuuuuuuu");
		System.out.println("no args contrsuctor");
		
	}

	Employee1(int id, String name) {
		this();
		System.out.println("all args contrsuctor");
		System.out.println(id);
		System.out.println(name);
	}

	public static void main(String[] args) {
//		Employee1 e=new Employee1();
		                
		Employee1 e1 =new Employee1(101,"subhan");		
	}

}
