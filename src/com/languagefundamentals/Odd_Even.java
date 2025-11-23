package com.languagefundamentals;

// WAP to check given number is even or odd
public class Odd_Even {

	public static void main(String[] args) {
		
         System.out.println("Even Numbers : ");
         for(short i = 0; i<10; i++) {
        	 if(i % 2 == 0) {
        		 System.out.println(i);
        	 }
         }
         
         
         System.out.println("odd Numbers : ");
         for(short i = 0; i<10; i++) {
        	 if(i % 2 != 0) {
        		 System.out.println(i + " ");
        	 }
         }
         
	}

}
