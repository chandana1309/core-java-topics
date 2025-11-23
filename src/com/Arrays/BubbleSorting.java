package com.Arrays;

public class BubbleSorting {

	public static void main(String[] args) {
		int[] n = { 50, 40, 30, 10, 5, 20 };
		int temp = 0;
		System.out.println("original array : ");
		for (int n1 : n) {
			System.out.print(n1+ " ");
		}
		for (int i = 0; i < n.length; i++) {
			for (int j = 0; j < n.length - 1; j++) {
				if (n[j + 1] < n[j]) {
					temp = n[j];
					n[j] = n[j + 1];
					n[j + 1] = temp;
				}
			}
		}
		System.out.println("  ");
		System.out.println("sorted array : ");
		for (int n1 : n) {
			System.out.print(n1+ " ");
		}
	}

}
