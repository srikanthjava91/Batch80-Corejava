package com.oops;

public class TestStudent {

	public static void main(String[] args) {

		Student s1 = new Student(1, "Pavan", 22, "Hyderabad", 26000.00);
		System.out.println(s1.toString());
		
		s1.studentInfo();
	}
}
