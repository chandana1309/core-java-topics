package com.languagefundamentals;

public class LiteralsDemo1 {

	public static void main(String[] args) {
	// octal literal starts with 0
    // octal  literals: base 8 & 0-7
		int a = 0123;
		int a1 = 053;
		byte a2 = 023;
		int a3 = 0b1010;
        int a4 = 037;	
		System.out.println(a);
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println(a4);
		
		// decimal literals : base 10 & 0-9
		int a5 = 234;
		int a6 = 789;
		int a7 = 139;
		float f = 03456;
		System.out.println(a5);
		System.out.println(a6);
		System.out.println(a7);
		System.out.println(f);
		
		//hexa decimal literals : base 16 & Range 0 to 9 & a-f or A-F
		int a8 = 'A';
		int a9 = 0x889;
		int a10 = 0xaaf;
		System.out.println(a8);
		System.out.println(a9);
		System.out.println(a10);
		
		
	}

}
