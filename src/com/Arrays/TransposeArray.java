package com.Arrays;

public class TransposeArray {

	public static void main(String[] args) {
		int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		int rows = arr.length;
		int cols = arr[0].length;

		int[][] transpose = new int[cols][rows];

		System.out.println("Original Array :");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				transpose[j][i] = arr[i][j];

				System.out.print(arr[i][j] + " ");

			}
			System.out.println();
		}
		System.out.println("Transposed Array : ");
		for (int i = 0; i < cols; i++) {
			for (int j = 0; j < rows; j++) {
				System.out.print(transpose[i][j] + " ");

			}
			System.out.println();
		}
	}
}
