package com.exceptionhandling;

public class TestUnchExDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		try {

			String s1 = "Srikanth";
			String s2 = "null";
			String s3 = null;

			System.out.println(s1.length());// 
			System.out.println(s2.length());// 4
			System.out.println(s3.length());// 0 null dot any operation is NullPointerException
			
		} catch (Exception e) {
			System.err.println("in catch");
			System.err.println(e.toString());
		}

		System.out.println("main method ended ");
	}
}
