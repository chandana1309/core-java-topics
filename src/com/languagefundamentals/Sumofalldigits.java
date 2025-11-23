package com.languagefundamentals;

import java.util.Scanner;

public class Sumofalldigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n = sc.nextInt(); //123
		int sum = 0;
		int r = 0;

		while (n != 0) {
			r = n % 10; 
			n = n / 10;
			sum = sum + r; 
		}
		System.out.println("sum of all digits of given number : " + sum);
		sc.close();
	}

}
