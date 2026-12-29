package com.exceptionhandling;

public class TestTryCatchCombinations04 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		try {
			String str = "";//
			int i = str.length();

			System.out.println(10 / i);

		} catch (NullPointerException e) {
			System.err.println("in SIOB !!");
		} catch (ArithmeticException e) {
			System.err.println("in AE");
		}

		finally {
			System.out.println("in finally !");
		}

		System.out.println("main method ended ");
	}
}
