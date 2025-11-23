package com.Arrays;

public class Selection_sort {

	public static void main(String[] args) {
		int[] n = { 10, 20, 40, 5, 30 };
		int temp = 0;

		System.out.println("Original array :");
		for (int n1 : n) {
			System.out.print(n1 + " ");
		}

		for (int i = 0; i < n.length; i++) {
			int min = i;
			for (int j = i + 1; j < n.length; j++) {
				if (n[j] < n[min]) {
					min = j;

				}

			}
			temp = n[i];
			n[i] = n[min];
			n[min] = temp;
		}

		System.out.println(" ");
		System.out.println("Sorted array :");
		for (int n1 : n) {
			System.out.print(n1 + " ");
		}

	}

}
