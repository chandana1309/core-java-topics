package com.languagefundamentals;

public class PrimeORNOT {
    //method
	public static boolean checkPrime(int n) {
		boolean status=true;//two
		
		for(int i=2;i<n;i++) {
			if(n%i==0) {
				status=false;
				break;
			}
		}
		
		
		return status;
		
	}
	
	
	
	public static void main(String[] args) {
		int a=10;
		boolean status=checkPrime(a);
		
		
		if(status) {
			System.out.println("prime");
		}
		else {
			System.out.println("not prime");
		}
//		int n=8;
//		int fcount = 0;
//		for(int i=1;i<=n;i++) {
//			if(n%i==0) {
//				fcount++;
//			}
//		}
//		
//		if(fcount==2) {
//			System.out.println(n+" is prime");
//		}
//		else {
//			System.out.println(n+" is not prime");
//		}
		
		
	}
	
}
