package com.languagefundamentals;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		System.out.println("main method started!");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number : ");
		int n = sc.nextInt();
		int temp = n;
		int r = 0;
		int result = 0;

		while (n != 0) {
			r = n % 10;
			n = n / 10;
			result = result + r * r * r;

		}

		if (temp == result) {
			System.out.println("given  number is a armstrong number");
		} else {
			System.out.println("given number is not an  armstrong number");
		}
		sc.close();
	}

}
