package com.oops.copy;

class Student implements Cloneable {

	int id;
	String name;//Immutable 
	Address address;//Mutable 

	public Student(int id, String name, Address address) {
		this.id = id;
		this.name = name;
		this.address = address;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

}

class Address {
	String city;

	public Address(String city) {
		this.city = city;
	}

}

public class TestShallowCopyDemo1 extends Object {

	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println("main method started !!");

		Address add = new Address("Hyderabad");
		Student s1 = new Student(1, "Rahul", add);

		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.address.city);
		System.out.println("---------------------");

		Student s2 = (Student) s1.clone();
		System.out.println(s2.id);
		System.out.println(s2.name);
		System.out.println(s2.address.city);
		System.out.println("---------------------");

		s2.address.city = "Banglore";
		System.out.println(s2.address.city);
		System.out.println(s1.address.city);//
		
		s2.name = "Srikanth";
		System.out.println(s2.name);
		System.out.println(s1.name);

		System.out.println("main method ended !!");

	}

}
