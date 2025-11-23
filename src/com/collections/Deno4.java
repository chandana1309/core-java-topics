package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Deno4 {

	public static void main(String[] args) {
		List<String> l = new ArrayList<>();
		l.add("Chandu");
		l.add("Sai");
		l.add("Ajay");
		l.add("yash");
		l.add("Leena");
		l.add("Sam");
		l.add("Pavan");
		l.add("Maagi");
		l.add("Sindhu");
		l.add(0, "laxmi");
		l.add(5, "Krish");
		l.set(7, "Rahul");
		l.remove(6);
		System.out.println(l.get(4));

		System.out.println(l);
		System.out.println(l.size());

		Iterator<String> it = l.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}

//		ListIterator<String> litr = l.listIterator();
//		while (litr.hasPrevious()) {
//			System.out.println(litr.previous());
//		}
	}

}
