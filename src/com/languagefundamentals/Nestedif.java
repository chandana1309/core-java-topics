package com.languagefundamentals;

import java.util.Scanner;

public class Nestedif {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to Naukri");

		System.out.println("Enter your name with surname : ");
		String name = sc.nextLine();

		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		sc.nextLine();

		if (age > 22 && age < 26) {
			System.out.println("you can apply for job");
			System.out.println("Enter your Degree qualification : ");
			String Degree = sc.nextLine();

			if (Degree.equalsIgnoreCase("BE") || Degree.equalsIgnoreCase("Bsc") || Degree.equalsIgnoreCase("Bcom")) {
				System.out.println("you can proceed further");
				System.out.println("Technologies you are familiar with : ");
				String Technologies = sc.nextLine();
				
				if (Technologies.equalsIgnoreCase("JFS") || Technologies.equalsIgnoreCase("PFS")) {
					System.out.println("now you can apply");
					System.out.println("No of years Experience : ");
					int Experience = sc.nextInt();
					
					if (Experience > 1 && Experience <= 3) {
						System.out.println("Okay you are eligible ");
					} else {
						System.out.println("you are not eligible ");
					}

				} else {
					System.out.println("you can't apply due to technologies");
				}
			}
			else {
				System.out.println("you can't proceed further because of your qualification");
			}
		} else {
			System.out.println("you must be above 25 or below 22 to apply !!");
		}
		sc.close();
	}

}
