package com.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapDemo {

	public static void main(String[] args) {
		Map<Character, String> m = new HashMap<>();
		m.put('A', "Apple");

		System.out.println(m.put('A', "Apple"));
		System.out.println(m.put('A', "Amla"));
		m.put('P', "Pineapple");
		m.put('O', "Orange");
		m.put('B', "Banana");
		m.put('W', "Watermelon");
		m.put('C', "Cherry");

		System.out.println(m);

		Set<Character> s = m.keySet();
		System.out.println(s);

		Collection<String> c = m.values();
		System.out.println(c);

		Set<Map.Entry<Character, String>> entries = m.entrySet();
		for (Map.Entry<Character, String> entry : entries) {
			System.out.println(entry);

		}
		System.out.println(m.containsKey('B'));
		System.out.println(m.containsValue("Pineapple"));
		System.out.println(entries);
		System.out.println(m.get('A'));
		
	}

}
