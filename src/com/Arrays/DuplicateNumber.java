package com.Arrays;

import java.util.Arrays;

public class DuplicateNumber {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 1, 2, 3, 4, 5, 2, 1 };
		Arrays.sort(arr);
//		              1 1 1 2 2 2 3 4 5
		System.out.println("Duplicate numbers are:");

		for (int i = 0; i < arr.length; i++) {// 0 1 2
			int count = 0;// 1

			while (i < arr.length - 1 && arr[i] == arr[i + 1]) {

				i++;
				count++;
			}
			if (count > 0) {
				System.out.println(arr[i]);
			}
		}
	}

}
