package com.languagefundamentals;

public class TernaryOpdemo {
	public static void main(String[] args) {
		int a = 21;
		int b = 35;
		int c = 53;
		int d = 13;
		
		int max = 0;
		max = (a > b) ? ((a > c) ? (a > d ? a : d) : (c > d ? c : d)) : ((b > c) ? (b > d ? b : d) : (c > d ? c : d));
		
		System.out.println("The biggest number is :" + max);

	}
}
