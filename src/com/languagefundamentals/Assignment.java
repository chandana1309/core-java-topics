package com.languagefundamentals;

// write a java program which contains 4 methods addition,sub,division,mul
// all methods should return result
public class Assignment {

	public static void main(String[] args) {
		System.out.println("main method started");

		System.out.println(addition());
		System.out.println(subtraction());
		System.out.println(multiplication());
		System.out.println(division());

		System.out.println("main method ended");

	}

	static int addition() {
		int a = 10;
		int b = 20;
		int c = a + b;
		return c;

	}

	static int subtraction() {
		int a = 20;
		int b = 10;
		int c = a - b;
		return c;
	}

	static int multiplication() {
		int a = 20;
		int b = 10;
		int c = a * b;
		return c;
	}

	static int division() {
		int a = 20;
		int b = 10;
		int c = a / b;
		return c;

	}
}
