package com.languagefundamentals;

public class Instanceof {

	public static void main(String[] args) {
        Integer i = 10;
        String s =  "java"; 
        String s1 =  null;
        Integer i1 = null;
        
        
        System.out.println(i instanceof Number);
        System.out.println(s instanceof String);
        System.out.println(i1 instanceof Object);
        System.out.println(s1 instanceof String );
        System.out.println(s1 instanceof Object);

	}

}
