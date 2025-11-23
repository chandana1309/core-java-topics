package com.languagefundamentals;

import java.util.Scanner;

public class Nested__if {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("main method started!!!!!!!!!");
        
        System.out.println("enter the username :");
    	String username = sc.nextLine();
    	
    	if(username.equalsIgnoreCase("admin")) {
    		System.out.println("username found");
    		System.out.println("enter your password");
    		int password = sc.nextInt();
    		if(password == 1234) {
    			System.out.println("password found");
    			System.out.println("enter your pin");
    			int pin = sc.nextInt();
    			if(pin == 9999) {
    				System.out.println("pin found");
    				System.out.println("what is your role :");
    				String role = sc.next();
    				if(role.equalsIgnoreCase("superuser")) {
    					System.out.println("access granted to superuser dashboard!!!!!");
    				}else {
    					System.out.println("role not authorized");
    				}
    			}else {
    				System.out.println("pin not found");
    			}
    			}else{
    				System.out.println("password not found");
    				}
    	}else {
    		System.out.println("user not found");
    	}
    	sc.close();
	}
}
