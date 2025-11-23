package com.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class SetDemo5 {

	public static void main(String[] args) {
		Set<Integer> s = new HashSet<>();

		s.add(10);
		s.add(1);
		s.add(78);
		s.add(32);
		s.add(53);
		s.add(13);
		System.out.println(s);

		Set<String> s1 = new LinkedHashSet<>();
		s1.add("Apple");
		s1.add("Cherry");
		s1.add("Mango");
		s1.add("Grapes");
		s1.add("PineApple");
		s1.add("Banana");
		System.out.println(s1);

		
	}

}
