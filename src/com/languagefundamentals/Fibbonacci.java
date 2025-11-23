package com.languagefundamentals;

public class Fibbonacci {

	public static void main(String[] args) {
       int a = 0;
       int b = 1;
       int c = 0;
       
       
//       a + b = c
//       0 + 1 = 1
//       1 + 1 = 2
//       1 + 2 = 3
//       2 + 3 = 5
       
       for(int i = 0 ; i <= 10; i++) { 
    	   c = a + b;
    	  System.out.println(c);
    	  a = b;
    	  b = c;
       }
      
	}
	

}
