package com.accessmodifers02;

import com.accessmodifers01.TestAccessDemo1;

public class TestAccessDemo3 extends TestAccessDemo1{

	public static void main(String[] args) {
		TestAccessDemo1 t1 = new TestAccessDemo1();

		///default data members we can not access 	outside of the packages.	
//		System.out.println(t1.a2);
//		System.out.println(t1.name2);
//		t1.method2();

		/// 	protected data members we cannot access outside of the packages directly.
		///		But, can able to access outside of the packages of sub classes 
		///  with sub class object reference only.
//		System.out.println(t1.a4);
//		System.out.println(t1.name4);
//		t1.method4();
		
		TestAccessDemo3 t3 = new TestAccessDemo3();
		System.out.println(t3.a4);
		System.out.println(t3.name4);
		t3.method4();
		
		

		///public data members can access outside of the packages 		
		System.out.println(t1.a3);
		System.out.println(t1.name3);
		t1.method3();
	}

}
