package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnChExDemo1 {

	public static void main(String[] args) {

		System.out.println("main method started !!");

		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("Enter a number : ");
			int a = sc.nextInt();

			System.out.println("Enter another number ");
			int b = sc.nextInt();

			System.out.println(a / b);
		}catch(InputMismatchException i) {
//			i.printStackTrace();
//			System.out.println(i.getMessage());
			System.err.print(i.toString());
		}

		sc.close();
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");

	}

}
