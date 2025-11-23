package com.languagefundamentals;

public class PrintPrimesInFibonacci {
	 //method
		public static boolean checkPrime(int n) {
			boolean status=true;//two
			if(n==1) {
				return false;
			}
			for(int i=2;i<n;i++) {
				if(n%i==0) {
					status=false;
					break;
				}
			}
			
			
			return status;
			
		}
		
	
	public static void main(String[] args) {
        int a=0;
        int b=1;
        int pcount=0;//5
        
//        System.out.print(a+" "+b+" ");//0 1 
        
		for(int i=2;i<=20;i++) {
			int c=a+b;//1
			
			if(checkPrime(c)) {
		        System.out.print(c+" ");
				pcount++;
			}
			if(pcount==5) {
				break;
			}
	        a=b;
	        b=c;
		}
	}

}
