package com.languagefundamentals;

import java.util.Scanner;

public class ArithematicOp {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value:");
		int a = sc.nextInt();
		System.out.println("enter the value:");
		int b = sc.nextInt();

		System.out.println("Addition:" + (a + b));
		System.out.println("Subtraction:" + (a - b));
		System.out.println("multiplication:" + a * b);
		System.out.println("Division:" + a / b);
		System.out.println("Modulo:" + a % b);
		  sc.close();
	}
}
