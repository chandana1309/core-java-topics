package com.languagefundamentals;

import java.util.Scanner;

public class Recursive_Factorial {

	public static void main(String[] args) {
		System.out.println("mai method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number to find fact");
    int n = sc.nextInt();
//    int fact=1;
//    for(int i=1;i<=n;i++) {
//    	fact=fact*i;
//    }
//   System.out.println(fact);

		// recursion --- calling method it self
	
		int fact=findfact(n);
		System.out.println(fact);
	}

	public static int findfact(int n) {
        if(n==0) {
        	return 1;
        }
		
		return n*findfact(n-1);  //5*fact(4);
		                          //5*4*fact(3)     5*4*3*fact(2) 5*4*3*2*1
	
	}
}


