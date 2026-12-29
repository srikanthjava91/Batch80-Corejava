package com.exceptionhandling;

public class TestUnChDemo3 {

	public static void main(String[] args) {

		System.out.println("main method strated ");

		try {
			System.out.println("in try ");
			System.out.println(10 / 0);
			System.out.println("Hello !!!");
			/// No exception of type Object can be thrown; an exception type must be a
			/// subclass of Throwable
		} catch (Throwable e) {
			System.out.println("in catch of E");
		}

		System.out.println("main method ended ");
	}

}
