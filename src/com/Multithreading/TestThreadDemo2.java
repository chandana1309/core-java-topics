package com.Multithreading;

public class TestThreadDemo2 extends Thread {

	public static void main(String[] args) {
		System.out.println("main method started ");
		System.out.println(Thread.currentThread().getName());
		long start = System.currentTimeMillis();
		System.out.println("start time :" + start);
	
		
		
		TestThreadDemo2 t = new TestThreadDemo2 ();
		method1();
		t.method2();
		
		long end = System.currentTimeMillis();
		System.out.println("end time :" + start);
		System.out.println("Exceution time : " + (end - start) + "ms");
		System.out.println("main method ended ");
	}
		static void method1() {
			System.out.println(Thread.currentThread().getName());
			System.out.println("method1 started");
			System.out.println("method1 started");
			System.out.println("method1 started");
			System.out.println("method1 started");
			System.out.println("method1 started");
		
	}
		
		
		void method2() {
			System.out.println(Thread.currentThread().getName());
			System.out.println("method2 started");
			System.out.println("method2 started");
			System.out.println("method2 started");
			System.out.println("method2 started");
		
		}
}


