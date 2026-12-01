package com.accessmodifers01;

public class TestAccessDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started from TestAccessDemo2");

		TestAccessDemo1 t1 = new TestAccessDemo1();

		/// default data members can access within the package of outside of the class. 		
		System.out.println(t1.a2);
		System.out.println(t1.name2);
		t1.method2();

		/// public data members can access within the package 		
		System.out.println(t1.a3);
		System.out.println(t1.name3);
		t1.method3();

		/// 	protected data members can also access within the package 		
		System.out.println(t1.a4);
		System.out.println(t1.name4);
		t1.method4();

//		private Data members, we cannot access outside of the classes.
//		System.out.println(t1.a1);
//		System.out.println(t1.name1);
//		t1.method1();

		System.out.println("main method ended from TestAccessDemo2");
	}
}
