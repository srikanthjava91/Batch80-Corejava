package com.accessmodifers01;

public class TestAccessDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started from TestAccessDemo2");

		TestAccessDemo1 t1 = new TestAccessDemo1();

//		private Data members, we cannot access outside of the classes.
//		System.out.println(t1.a1);
//		System.out.println(t1.name1);
//		t1.method1();

		System.out.println("main method ended from TestAccessDemo2");
	}
}
