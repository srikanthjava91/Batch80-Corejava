package com.oops.abstraction;

public class Dog implements Animal {
	
	String name = "Dog";

	@Override
	public void sound() {
		System.out.println("Dog sounds like Bow bow !!");
	}

	@Override
	public void eat() {
		System.out.println("Dog eats mostly non-veg !!");
	}

	public void walk() {
		System.out.println("Dog can walk and also runs like anything !!");
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}

}
