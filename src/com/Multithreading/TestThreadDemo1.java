package com.Multithreading;

public class TestThreadDemo1 extends Thread {

	public static void main(String[] args) {
		System.out.println("main method started !!!");
		System.out.println("m :" + Thread.currentThread().getName());
		TestThreadDemo1 t = new TestThreadDemo1 ();
		t.start();
		
		for(int i =0;i<=100;i++) {
			System.out.println("main");
		}
		}

	@Override
		public void run() {
			System.out.println("m1 :" + Thread.currentThread().getName());
			
			for(int i =0;i<=100;i++) {
				System.out.println("method1");
			}
		

	}

}
