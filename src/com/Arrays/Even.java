package com.Arrays;

import java.util.Scanner;

public class Even {

	public static void main(String[] args) {
		int[][] arr = new int[2][2];

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the array values : ");

		for (int i = 0; i < arr.length; i++) {

			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = sc.nextInt();

			}
		}
		System.out.println("Even numbers from array : ");
		for (int i = 0; i < arr.length; i++) {

			for (int j = 0; j < arr[i].length; j++) {

				if (arr[i][j] % 2 == 0) {
					System.out.println(arr[i][j]);
				}
			}
			sc.close();
		}
		
	}

}
