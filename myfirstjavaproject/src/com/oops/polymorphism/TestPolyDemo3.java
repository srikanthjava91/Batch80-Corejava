package com.oops.polymorphism;

public class TestPolyDemo3 {

	void main() {
		System.out.println("main method started ");

//		add(10, 10);//The method add(int, float) is ambiguous for the type TestPolyDemo3

		System.out.println("main method ended ");

	}

//	void add(int i, int j) {
//		System.out.println("int i & int j method called ");
//	}

	void add(int i, float j) {
		System.out.println("int i & float j method called ");
	}
//
	void add(float i, int j) {
		System.out.println("float i & int j method called ");
	}
//
//	void add(float i, float j) {
//		System.out.println("float i & float j method called ");
//	}
}
