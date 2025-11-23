package com.languagefundamentals;

public class PrimenumberwithFibanocci {
	static boolean Checkprime(int num) {
		for (int i = 2; i <= num; i++) {
			if (num % i == 0) {
				return false;
				}else {
					return true;
				}
		}
		
		return false;

	}

	public static void main(String[] args) {
		int count = 0;
		int a = 0;
		int b = 1;
		int c;
		for(int i = 0;count < 5;i++) {
			c = a + b;
			a = b;
			b = c;
			System.out.println("");
			
		}
 
	}

}
