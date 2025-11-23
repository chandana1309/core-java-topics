package com.languagefundamentals;

import java.util.Scanner;

public class RelationalOp {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value:");
		int a = sc.nextInt();
		System.out.println("enter the value:");
		int b = sc.nextInt();
		System.out.println(a == b);
		System.out.println(a != b);
		
		
//		string
		String s1 = "Chandana";
		String s2 = new String("Chandana");
		System.out.println(s1 == s2);
		System.out.println("Chandana");
		System.out.println("Sai");
		System.out.println(s1.equals(s2));
		
		  sc.close();

	}

}
