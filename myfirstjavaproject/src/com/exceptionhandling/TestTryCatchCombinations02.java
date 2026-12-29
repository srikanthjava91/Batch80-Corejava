package com.exceptionhandling;

public class TestTryCatchCombinations02 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		try {
			System.out.println("in try ");
			return;
		} catch (Exception e) {
			System.err.println("in catch ");
			e.printStackTrace();
		} finally {
			System.out.println("in finally ");
		}

		System.out.println("main method ended ");
	}

}
