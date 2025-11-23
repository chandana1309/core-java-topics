package com.languagefundamentals;

import java.util.Random;
import java.util.Scanner;

public class Guessthenumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			Random r = new Random();
			int a=r.nextInt(1, 10);
			System.out.println(a);
			int count=0;
			for(int i=1;i<=3;i++) {
				System.out.println("chance :"+i);

				int n =sc.nextInt();
				if(n==a) {
					System.out.println("you won");
					break;
				}else {
					System.out.println("try again");
					count++;
				}
			}
			if(count==3) {
				System.out.println("better luck next time");
			}
			
			
		sc.close();	
	}

}
