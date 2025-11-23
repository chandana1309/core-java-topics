package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestLaptop {

	public static void main(String[] args) {
		Laptop l1 = new Laptop("Intel Graphics", "Dell", 100000, 32);
		Laptop l2 = new Laptop("Elite Book", "HP", 80000, 16);
		Laptop l3 = new Laptop("Thinkpad", "Lenavo", 60000, 8);
		Laptop l4 = new Laptop("Mac", "Apple", 160000, 32);
		Laptop l5 = new Laptop("I5 processor", "Asus", 70000, 16);

		List<Laptop> laplist = new ArrayList<>();
		laplist.add(l1);
		laplist.add(l2);
		laplist.add(l3);
		laplist.add(l4);
		laplist.add(l5);

		Comparator<Laptop> c = new Comparator<Laptop>() {

			@Override
			public int compare(Laptop o1, Laptop o2) {
				if (o1.getPrice() < o2.getPrice()) {
					return -1;
				} else if (o1.getPrice() > o2.getPrice()) {
					return 1;
				} else {
					return 0;
				}

			}

		};
		
		Collections.sort(laplist, c);

		for (Laptop l : laplist) {
			System.out.println(l);

		}
	}

}
