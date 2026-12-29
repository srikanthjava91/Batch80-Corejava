package com.exceptionhandling;

public class TestTryCatchCombnations03 {

	void main(String[] args) {
		System.out.println("main method started !!");
		System.out.println(add());
		System.out.println("main method ended !!");
	}

	int add() {

		try {
			System.out.println("in try");
			System.out.println(10 / 0);
			return 222;
		} catch (Exception e) {
			return 333;
		} finally {
			return 444;
		}
	}
}
