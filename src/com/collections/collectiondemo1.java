package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class collectiondemo1 {

	public static void main(String[] args) {
		Collection<Integer> c = new ArrayList<>();
		c.add(100);
		c.add(null);
		c.add(200);
		
		Collection<String> c1 = new ArrayList<>();
		c1.add("Chandana");
		c1.add("sahithi");
		System.out.println(c);
		System.out.println(c1);
	}

}
