package com.languagefundamentals;

import java.util.Scanner;

public class PrimeNumber {
	static boolean checkPrime (int n) {
		boolean status = true;
		
		if (n == 0 || n == 1) {
			status = false;
		}else {
			for(int i = 2; i < n; i++) {
				if(n % i == 0) {
					status = false;
					break;
					
				}
			}
		}
		
		return status;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the prime numbers : ");
		int num = sc.nextInt();
		for(int i = 1; i <= num; i++) {
			if(checkPrime(i)) {
				System.out.print(i);
			}
		}
		

		sc.close();
	}

}
