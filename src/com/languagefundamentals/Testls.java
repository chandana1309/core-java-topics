package com.languagefundamentals;

import java.util.Scanner;

public class Testls {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");
		System.out.println("enter the age : ");
		int age = sc.nextInt();
// conditional statements or decision making statements

		if (age > 18) {
			System.out.println("eligible for voting");

			System.out.println("helloo");
		} else
			System.out.println("not eligible for voting");

	}

}
