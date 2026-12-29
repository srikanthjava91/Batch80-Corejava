package com.oops.abstraction;

public interface Animal {

	// Interfaces cannot have constructors
//	Animal(){
//		
//	}

	// final variables
	public static final String ORG_NAME = "VCUBE";

	// abstract methods
	public abstract void sound();

	public abstract void eat();

	public abstract void walk();

	///Whenever we added new functionality in interface
	///then all implemented classes must need to implement the newly added method. 
	public abstract void run();

	///In java, to avoid Backward compatibility problems 
	///and to provide utility behavior for all the classes, we use default methods.
	///default methods can override.
	///default methods can use only in interfaces but not in classes.
	public default void jump() {
		System.out.println("Animals can Jump ");
		hello();

	}

	public default void sleep() {
		System.out.println("Of course animals can sleep for 6 to 8 hrs ");
		hello();
	}

	///From java 1.9 private methods introduced to provide re-usability to avoid 
	///duplicate code from default & static methods 
	private static void hello() {
		System.out.println("Hello");
		System.out.println("Hello");
		System.out.println("Hello");
		System.out.println("Hello");
		System.out.println("Hello");
	}

	/// static methods also introduced for providing utility constant behavior 
///in all the classes, here, static methods cannot override.
///No one cannot change the behavior of static.
///where, static methods can able to access only by using interface name.
	public static void breath() {
		System.out.println("of course without breathing animals cannot survive !!");
		hello();
	}

	public static void main(String[] args) {
		System.out.println("Hello Animal !!");
		breath();
	}
}
