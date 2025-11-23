package com.collections;

import java.util.Deque;
import java.util.LinkedList;

public class TestDequeDemo {

	public static void main(String[] args) {
		Deque<Integer> d = new LinkedList<>();
		d.offerFirst(2);
		d.offerLast(10);
		d.offerFirst(1);
		d.offerLast(3);
		
		
		d.pollFirst();
		d.pollLast();
		System.out.println(d.peek());
		System.out.println(d);
		
	}

}
