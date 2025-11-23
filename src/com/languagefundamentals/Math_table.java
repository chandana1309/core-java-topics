package com.languagefundamentals;

import java.util.Scanner;

// WAP for math table
//input = 5, 10
//output = 5 * 1 = 5
//5 * 1 = 5
//5 * 2 = 10
//5 * 3 = 15
//5 * 4 = 20
//5 * 5 = 25

public class Math_table {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number : ");
		int num = sc.nextInt();
		
		System.out.println("enter a number to reach : ");
		int n = sc.nextInt();
		
		
		for(int i = 1; i < n; i++) {
			System.out.println(num + " * " + i + " = " + (num*i) );
		}

		sc.close();

	}
}
