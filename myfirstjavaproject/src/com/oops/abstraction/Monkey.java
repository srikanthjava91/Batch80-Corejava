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

	/// Default methods are allowed only in interfaces.
	/// While overriding we should should not use default keyword
	@Override
	public void jump() {
		System.out.println("Monkeys can jump higher than any animals !!");
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub

	}

}
