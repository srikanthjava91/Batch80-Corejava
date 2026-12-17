package com.oops.abstraction;

public class Monkey implements Animal {

	@Override
	public void sound() {
		System.out.println("Kich kich !!!!!!");

	}

	@Override
	public void eat() {
		System.out.println("Monkney likes to eat Banana !!");

	}

	@Override
	public void walk() {
		System.out.println("Monkey can walk and also Jumps !!");

	}

}
