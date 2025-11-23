package com.languagefundamentals;

import java.util.Scanner;

public class Testdemols {
	public static void main(String args[]) {
	
      Scanner sc = new Scanner(System.in);
      System.out.println("main method started");
     
      System.out.println("enter a value : ");
      int a = sc.nextInt();
      System.out.println("enter b value : ");
      int b = sc.nextInt();
      System.out.println("enter a symb like + - * / %  : ");
      char symb = sc.next().charAt(0);
      
      int result = 0;
      
     switch(symb) {
    	 case '+' -> result = a + b;
    	 case '-'->   result = a - b;
    	 case '*'-> result = a * b;
    	 case '/'-> result = a / b;
    	 case '%'-> result = a % b;

    	 default -> System.out.println("invalid");
     }
     System.out.println("result :" + result);
     
      sc.close();
      
	}
}
