package com.Inheritance;

class flower1 {
	String color = "Yellow";
	int flowers = 8;
	int petals = 100;

	void method1() {
		System.out.println("java");
	}

	void method2() {
		System.out.println("inheritance");
	}

}

class flower2 extends flower1 {

	String color = "red";
	int flowers = 18;
	int petals = 1000;

	@Override
	void method1() {
		System.out.println("oops");
	}

}

public class Flower {

	public static void main(String[] args) {
		flower1 f = new flower1();
		System.out.println(f.color);
		System.out.println(f.flowers);
		System.out.println(f.petals);
		f.method1();

	}
}
