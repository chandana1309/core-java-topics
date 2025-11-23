package com.languagefundamentals;

public class TestTypesOfVariablesDemo1 {
    //primitive + instance      
	int a1 = 67;
  	//object + instance
    String name1 = "Chandana";
    
    //primitive + static
    static int a2 = 53;
    // object = static
    static String name2 = "Sindhu";
	public static void main(String[] args) {
		// local variables
		int a3 = 13;
		
    // Accessing instance by using object reference variable		
		TestTypesOfVariablesDemo1 t1 = new TestTypesOfVariablesDemo1();
		System.out.println(t1.a1);
		System.out.println(t1.name1);
		
	// Accessing static data without using object 	
		System.out.println(a2);
		System.out.println(name2);
		
	// Accessing local variables
		System.out.println(a3);
	}

}
