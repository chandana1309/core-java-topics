package com.collections;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueueDemo8 {

	public static void main(String[] args) {
		Queue<Integer> q = new LinkedList<>();
		
//		q.add(1);
//		q.add(10);
//		q.remove();
//		System.out.println(q.element());
		
//		q.offer(7);
//		q.offer(null);
//		q.offer(9);
		q.poll();		
		System.out.println(q);
		System.out.println(q.peek());
	}

}
