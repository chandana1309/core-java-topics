package com.languagefundamentals;

import java.util.Scanner;

public class Binary {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		int r = 0;
		int[] arr = new int[100];
		int i = 0;

		while (num != 0) {
			r = num % 2;
			num = num / 2;
			arr[i] = r;
			i++;
		}
		for (int j = i - 1; j >= 0; j--) {
			System.out.print(arr[j] + " ");
		}
	}

}
