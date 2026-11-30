package com.accessmodifers01;

public class TestAccessDemo1 {

	private int a1 = 18;
	private String name1 = "Virat";

	private void method1() {
		System.out.println("method1 called ");
	}

	public static void main(String[] args) {
		System.out.println("main method started  fromTestAccessDemo1  ");

//		private data members can access within the class 
		TestAccessDemo1 t1 = new TestAccessDemo1();
		System.out.println(t1.a1);
		System.out.println(t1.name1);
		t1.method1();

		System.out.println("main method ended from TestAccessDemo1");
	}
}
