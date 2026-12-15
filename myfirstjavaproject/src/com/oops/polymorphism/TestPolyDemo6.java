package com.oops.polymorphism;

//var args --> variable arguments 
public class TestPolyDemo6 {

	void main(String... args) {
		System.out.println("main method started ");

		int[] ar = {};

		add(ar);// we can pass array for var args.
		add(10, 20);
		add(10, 20, 30);
		add(10, 20, 30, 40);
		add(10, 20, 30, 40, 50);

		System.out.println("main method ended ");
	}

	/// Whenever we want to call, 
///same method with same data type values, 
///then go and create the same methods ... (3 dots)
///will consider as Variable arguments - var args.
///
///var args internally working like a array.
///var arg can replace array but array cannot replace var arg.
///
///var arg must be last parameter.
	// int[] a
	void add(int... numbers) {
		int sum = 0;
		for (int n : numbers) {
			sum = sum + n;
		}
		System.out.println(sum);
	}

}
