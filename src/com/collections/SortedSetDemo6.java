package com.collections;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetDemo6 {

	private static final String name = null;

	public static void main(String[] args) {

		SortedSet<Integer> ss = new TreeSet<>();
		ss.add(21);
		ss.add(13);
		ss.add(19);
		ss.add(29);
		ss.add(24);
		ss.add(27);

		System.out.println(ss);
		System.out.println(ss.first());
		System.out.println(ss.last());
		System.out.println(ss.reversed());
		System.out.println(ss.subSet(19, 29));
		System.out.println(ss.tailSet(24));
		System.out.println(ss.headSet(24));

		SortedSet<String> ss1 = new TreeSet<>();
		ss1.add("Tomato");
		ss1.add("potato");
		ss1.add("Onion");
		ss1.add("chilly");
		ss1.add("Carrot");
		ss1.add("Beetroot");
		System.out.println(ss1);
		System.out.println(ss1.headSet("Carrot"));

	}

}
