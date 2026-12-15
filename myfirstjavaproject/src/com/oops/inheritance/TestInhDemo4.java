package com.oops.inheritance;

//Q) Why Java does not support Multiple Inheritance ..? 
//Because of two reasons : 

//1) Method Ambiguity 
//2) Constructor Ambiguity 

//The above problems we can consider as Diamond problem.
//The hierarchy of the type Test1 is inconsistent.
//Cycle detected: the type Test1 cannot extend/implement itself or one of its own member types

//hybrid Inheritance : One class extends another class and also implements interface.
// it's a combination of Multi-level + Hierarchical Inheritance 

///Hierarchical Inheritance : Two classes extends only one parent 

class Test1 {

	Test1() {
		System.out.println("Test1 no-arg constructor called ");
	}

	void method1() {
		System.out.println("Test1 method called ");
	}

}

class Test2 {

	void method1() {

	}

}

///Whenever a class extends Multiple classes will consider as multiple Inheritance 
///but that is not possible in java with classes.
///While, extends two classes itself will give you compile time error.(Syntax error on token ",", . expected)
///
///this process will consider as Diamond problem, Why because, 
///If Test1 contains method1() and Test2 contains method1() 
///then which method1 should execute with Test3 object is the concept called Method Ambiguity.(confusion)
///
///
///Whenever we call, Constructor from the child while creating the object, 
///by default whether we call it or not implicitly  super() will call.
///
///SO, When we extends multiple classes, which class super() method should call is the Constructor ambiguity. 
///
class Test3 extends Test1 {

	Test3() {

		System.out.println("Test3 no-arg constructor called ");
	}
}

public class TestInhDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Test3 t = new Test3();
		t.method1();

		System.out.println("main method ended");

	}

}
