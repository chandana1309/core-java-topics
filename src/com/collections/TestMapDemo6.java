package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class TestMapDemo6 {
//WAP to find the each  occurrence in a given string
//	input: aabbccc
//	output: a --> 2   b --> 2   c --> 3
	public static void main(String[] args) {
		System.out.println("main method started  !!");
		Scanner sc = new Scanner(System.in);
		
		Map<Character,Integer> map = new HashMap<>();
		System.out.println("Enter a string :");
		String str = sc.nextLine();

		char[] ch = str.toCharArray();
		
		for(char c : ch ) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}else {
				map.put(c, 1);
			}
			
		}
	Set<Map.Entry<Character,Integer>> entries=map.entrySet();
	for(Map.Entry<Character,Integer> e : entries) {
		System.out.println(e.getKey() + " : " + e.getValue());
	}
		System.out.println(entries);
	
		
		sc.close();
	}

}
