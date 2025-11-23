package com.languagefundamentals;

import java.util.Scanner;

public class HCF {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :");
		int a = sc.nextInt();
		System.out.println("Enter the number :");
		int b = sc.nextInt();

		int hcf = 0;
		int min = Math.min(a, b);

		for (int i = 1; i <= min; i++) {
			if ((a % i == 0) && (b % i == 0)) {
				hcf = i;
			}
		}
		System.out.println("HCF of a given number : " + hcf);

		sc.close();
	}

}
