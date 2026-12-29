package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnChExDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		Scanner sc = new Scanner(System.in);
		int a = 0;
		int b = 0;

		try {
			System.out.println("Enter a number : ");
			a = sc.nextInt();

			System.out.println("Enter another number ");
			b = sc.nextInt();
		} catch (InputMismatchException i) {
			i.printStackTrace();
		}

//		if(b!=0) {
//			System.out.println(a/b);
//		}else {
//			System.out.println("Please enter non zero values ");
//		}

		try {
			System.out.println(a / b);
		} catch (ArithmeticException ae) {
//			ae.printStackTrace();
//			System.err.println(ae.getMessage());
//			System.err.println(ae.toString());
		}

		System.out.println("main method ended !!");
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");

	}

}
