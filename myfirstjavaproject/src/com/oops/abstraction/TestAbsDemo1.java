package com.oops.abstraction;

public class TestAbsDemo1 {

	public static void main(String[] args) {

		System.out.println("TestAbs main method started ");

		Interf1 i1 = new TestInterf1();
		i1.method1();
		i1.method2();
		i1.method3();
		i1.method4();
		i1.method5();

		System.out.println("-------------------------");
		Interf1 i2 = new TestInterf2();
		i2.method1();
		i2.method2();
		i2.method3();
		i2.method4();
		i2.method5();
		System.out.println("------------------------");
		///Cannot instantiate the type TestAbs
//		TestAbs t = new TestAbs();
		
		TestAbs i3 = new TestInterf3();
		i3.method1();
		i3.method2();
		i3.method10();
		
	

		System.out.println("TestAbs main method ended ");

	}

}
