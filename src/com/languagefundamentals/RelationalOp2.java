package com.languagefundamentals;

import java.util.Scanner;
public class RelationalOp2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter the value:");
		int a = sc.nextInt();
		System.out.println("enter the value:");
		int b = sc.nextInt();
		System.out.println(a < b);
		System.out.println(a <= b);

		System.out.println(a > b);

		System.out.println(a >= b);


		  sc.close();	
	}
     
}
