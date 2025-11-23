package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Demo3 {

	public static void main(String[] args) {
		Collection<Integer> c = new ArrayList<>();
		System.out.println(c.hashCode());
		c.add(10);
		
		Collection<Integer> c1 = new ArrayList<>();
		System.out.println(c1.hashCode());
		c1.add(10);		
		
		System.out.println(c.equals(c1));


	}

}
