package com.exceptionhandling;

public class TestUnCheckedExDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		int[] numbers = new int[5];// 0 1 2 3 4

		try {

			numbers[0] = 10;
			numbers[1] = 20;
			numbers[2] = 30;
			numbers[3] = 40;
			numbers[4] = 50;
			numbers[5] = 60;

		} catch (ArrayIndexOutOfBoundsException ar) {
			System.out.println(ar.toString());
		}

		for (int i = 0; i < numbers.length; i++) {
			System.out.println(numbers[i]);
		}

		System.out.println("main method ended ");
	}

}
