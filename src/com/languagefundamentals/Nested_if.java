package com.languagefundamentals;
import java.util.Scanner;

public class Nested_if {

	
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter yop");
		int yop = sc.nextInt();
		if(yop>=2023) {
			System.out.println("congratulations you are entered!!wait");
			System.out.println("please enter you branch!");
			String branch = sc.next();
			if(branch.equals("cse")) {
				System.out.println("come in !!");
				System.out.println("enter your percentage@@");
				double per = sc.nextDouble();
				if(per >= 75) {
					System.out.println("super you can apply");
				}
				else {
					System.out.println("sorry your score less than our expectations!!!!!!");
				}
			}
			else {
				System.out.println("your branch doesnt match sorry");
			}
		}
		else {
			System.out.println(" you are not eligible due to yop");
		}
	}
}
