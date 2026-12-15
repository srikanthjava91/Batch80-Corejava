package com.oops.polymorphism;

import java.util.Scanner;

public class TestPolyDemo5 {

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a lenght");

		int l = sc.nextInt();

		System.out.println("Enter a breadth");

		int b = sc.nextInt();

		double arRec = findArea(l, b);
		System.out.println("Area of Rectangle " + arRec);
	}

	double findArea(int length, int breadth) {
		return length * breadth;
	}

	double findArea(double side) {
		return side * side;
	}

	double findArea(float radius) {
		return Math.PI * radius * radius;
	}

	double findArea(float b, double h) {
		return 0.5 * b * h;
	}

}
