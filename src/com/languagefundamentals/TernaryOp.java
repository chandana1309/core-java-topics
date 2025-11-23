package com.languagefundamentals;

public class TernaryOp {

	public static void main(String[] args) {
      int a = 10;
      int b = 20;
      int max = 0;
      max = (b>a)?b:a;
      System.out.println("the max no:" +max);
      
      
      String s = "chandana";
      String s1 = "Chandu";
      String maxs = null;
      maxs = (s.length()>s1.length())?s:s1;
      System.out.println("string length:"+maxs);
      
      int x = 1;
      int y = 2;
      int z = 3;
      int max1 = 0;
      max1 = (x>y)?(x>z?x:z):(y>z?y:z);
      System.out.println("the max1 no:" +max1);
	}

}
