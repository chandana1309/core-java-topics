package com.Arrays;

import java.util.Scanner;

public class TestdemoLS {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter first number (a): ");
		int a = sc.nextInt();

		System.out.print("Enter second number (b): ");
		int b = sc.nextInt();

		System.out.print("Enter third number (c): ");
		int c = sc.nextInt();

		System.out.print("Enter fourth number (d): ");
		int d = sc.nextInt();

		int biggest;

		if (a >= b && a >= c && a >= d) {
			biggest = a;
		} else if (b >= a && b >= c && b >= d) {
			biggest = b;
		} else if (c >= a && c >= b && c >= d) {
			biggest = c;
		} else {
			biggest = d;
		}

		System.out.println("The biggest number is: " + biggest);
	}
}

