package com.languagefundamentals;

public class LogicalOp {

	public static void main(String[] args) {
       int a = 1;
       int b = 2;
       int c = 3;
//     System.out.println(true && true); //TRUE
       System.out.println(a < b  &&  b < c);
//      System.out.println(true && false); // FALSE
       System.out.println(a < b && c < b);
//       System.out.println(false && false);  //FALSE
       System.out.println(a > b && b > c);
//       System.out.println(false && true);  //FALSE- DEADCODE
       System.out.println(b > c && a <b);

       System.out.println("LOGICAL OR****************************");
//       System.out.println(true || true); //TRUE
       System.out.println(a < b  ||  b < c);
//      System.out.println(true || false); // TRUE
       System.out.println(a < b || c < b);
//       System.out.println(false || false);  //FALSE
       System.out.println(a > b || b > c);
//       System.out.println(false || true);  //TRUE- DEADCODE
       System.out.println(b > c || a <b);
       
	}

}
