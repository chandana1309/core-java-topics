package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ChocolateDemo {

	public static void main(String[] args) {

		TestDemoChocolate8 t1 = new TestDemoChocolate8("Amul Dark Chocolate", "Black", 199, "Smooth");
		TestDemoChocolate8 t2 = new TestDemoChocolate8("MilkyBar", "yellow", 50, "Creamy");
		TestDemoChocolate8 t3 = new TestDemoChocolate8("KitKat", "Red", 20, "Crunchy");
		TestDemoChocolate8 t4 = new TestDemoChocolate8("DairyMilk", "Blue", 180, "Smooth");

		List<TestDemoChocolate8> listChocolate = new ArrayList<>();
		listChocolate.add(t1);
		listChocolate.add(t2);
		listChocolate.add(t3);
		listChocolate.add(t4);
		
		System.out.println();
		Collections.sort(listChocolate);
//		System.out.println(listChocolate);
		
		for(TestDemoChocolate8 td : listChocolate) {
			System.out.println(td);
			
		}
		
	}

}
