package com.Arrays;

public class Even_Odd {

	public static void main(String[] args) {
		int[] num = new int[5];

		num[0] = 12;
		num[1] = 1;
		num[2] = 10;
		num[3] = 9;
		num[4] = 17;

		System.out.println("print the even nummbers");
		for (int i = 0; i < num.length; i++) {
			if (num[i] % 2 == 0) {
				System.out.println(num[i] + " ");
			}
		}
		System.out.println("print the odd nummbers");
		for (int i = 0; i < num.length; i++) {
			if (num[i] % 2 == 0) {
				System.out.println(num[i] + " ");
			}
		}

	}

}
