package com.languagefundamentals;

import java.util.Scanner;

public class IF_else_if {

	public static void main(String[] args) {
//		student A-90above B-65-90 C-50-65 D-35-50   F-less 35

		Scanner s=new Scanner(System.in);
		System.out.println("enter percentage pleaseeeeeeeeeeeeeeeeee");
		int marks = s.nextInt();
		if (marks > 90) {
			System.out.println("A");
		} else if (marks > 65 && marks < 90) {
			System.out.println("B");
		} 
		else if (marks > 50 && marks < 65) {
			System.out.println("C");
		} 
		else if (marks > 35 && marks < 50) {
			System.out.println("D");
		} 
		else {
			System.out.println("you fail go get lost!!!!!!!!!!!!!!!!!!!!!!!!!");
		}
	}

}
