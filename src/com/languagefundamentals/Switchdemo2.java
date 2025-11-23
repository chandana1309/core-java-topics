package com.languagefundamentals;

import java.util.Scanner;

public class Switchdemo2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" Welcome to the food ordering system ");
		System.out.println(" MENU ");
		System.out.println(" 1. Pizza - $20 ");
		System.out.println(" 2. Burger - $50 ");
		System.out.println(" 3. Sandwich - $30 ");
		System.out.println(" 4. Frenchfreies - $40 ");
		System.out.println(" 5. Donuts - $60 ");

		System.out.println("Enter the number of fooditems you want to order (1-5) : ");
		int choice = sc.nextInt();

		switch (choice) {
		case 1 -> System.out.println("you selected : Pizza - $20 ");
		case 2 -> System.out.println("you selected : Burger - $50 ");
		case 3 -> System.out.println("you selected : Sandwich - $30 ");
		case 4 -> System.out.println("you selected : Frenchfreies - $40 ");
		case 5 -> System.out.println("you selected : Donuts - $60 ");

		default -> System.out.println("Invalid choice");
		}

		sc.close();

	}

}
