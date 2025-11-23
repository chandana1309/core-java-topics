package com.languagefundamentals;
//write a java program to find how many objects are created
public class Assignment02 {
	static int count = 0;
	static Assignment02 A = new Assignment02();
	static Assignment02 A1 = new Assignment02();
	static Assignment02 A2 = new Assignment02();
	static Assignment02 A3 = new Assignment02();

	public static void main(String args[]) {
		display();
	}

	{
		System.out.println("instance method");
		count++;
	}

	static void display() {
		System.out.println(count);
	}

}
