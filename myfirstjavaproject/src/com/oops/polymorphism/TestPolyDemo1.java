package com.oops.polymorphism;

//byte short int long float double 
public class TestPolyDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started ");// String

		TestPolyDemo1 t1 = new TestPolyDemo1();
		
		byte b = 10;
		short s = 20;
		
		System.out.println(b);
		System.out.println(s);

		System.out.println(100);// int
		System.out.println(9972677655L);// long

		System.out.println(100.5F);// float
		System.out.println(200.00);// double

		System.out.println('M');// char

		char[] ch = { 'A', 'B', 'C' };
		System.out.println(ch);// Array Of Characters
		System.out.println(false);// boolean
		System.out.println(t1);
		
		System.out.println("main method ended ");// String
	

	}
}
