package com.Arrays;

public class Sum_Avg {

	public static void main(String[] args) {
		int[] n = { 23, 54, -10, 98, 67, 59, 99, -22, 90 };
		System.out.println(n);
		int sum = 0;
		int avg = 0;
		for(int i = 0; i < n.length; i++) {
			sum = sum + n[i];
		}
		avg = sum/n.length;
		System.out.println("Sum of all numbers : "  + sum);
		System.out.println("Avg of all numbers : "  + avg);
	}

}
