package com.collections;

import java.util.IdentityHashMap;
import java.util.Map;

public class TestMapDemo7 {

	public static void main(String[] args) {
		String s = "Krishna";
	 	String s1 = "Krishna";
		Map<String, String> m = new IdentityHashMap<>();
		m.put(s, "Shiva");
		m.put(s1, "Radha");
 
		System.out.println(m);
	}
 
}
