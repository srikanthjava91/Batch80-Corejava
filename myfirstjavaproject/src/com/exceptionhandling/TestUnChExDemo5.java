package com.exceptionhandling;

public class TestUnChExDemo5 {

	public static void main(String[] args) {

		System.out.println("main method started");

		try {
			String str3 = "Srikanth";
			System.out.println(str3.charAt(10));

			System.out.println(10 / 0);

		} catch (StringIndexOutOfBoundsException s) {
			System.err.println("in catch of SIOBE");
			System.err.println(s.toString());
		} catch (ArithmeticException a) {
			System.err.println("In catch of AR");
			System.err.println(a.toString());
		}

		try {
			String str = "123";
			/// Convert from String to Integer
			int i = Integer.parseInt(str);
			System.out.println(i * 2);// 246

			String str1 = "ten";
			int i1 = Integer.parseInt(str1);
			System.out.println(i1 * 10);//

		} catch (NumberFormatException n) {
			System.err.println(n.toString());
		}
		System.out.println("main method ended");
	}
}
