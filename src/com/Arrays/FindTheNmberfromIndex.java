package com.Arrays;

import java.util.Scanner;

public class FindTheNmberfromIndex {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = { 1, 2, 3, 4, 5 };
		System.out.println("Enter the index :");
		int index = sc.nextInt();
		if (index < arr.length) {
			System.out.println(arr[index]);
		} else {
			System.out.println("this is not valid!!!!!!!!!!!!");
		}
  sc.close();
	}

}
