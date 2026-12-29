package com.exceptionhandling;

public class TestTryCatchCombinations05 {

	public static void main(String[] args) {
		try {
			System.out.println("in try ");
//			System.out.println(10 / 0);//AE 
//			System.out.println(0 / 0);//AE

//			System.out.println(10.5 / 0);// Infinity
//			System.out.println(0.0 / 0);////NaN
//			System.out.println(0.0 / 0.0);//NaN

		} catch (Exception e) {
			System.out.println("in catch ");
			System.err.println(e.toString());
		}
	}

}
