package com.oops.abstraction;

interface In1 {
	void method1();

	void method2();

	default void metho5() {

	}
}

interface In2 {

	void method2();

	void method3();

	default void metho5() {

	}

}

/// one interface can extends, multiple interfaces
/// 
/// Because of unique implementation from the classes, interfaces can provide
/// multiple inheritance.
interface In3 extends In2, In1 {

	@Override
	default void metho5() {
		In1.super.metho5();
	}

}

class Test {
	public void method2() {
		System.out.println("method2 called ");

	}

}

class TestIn extends Test implements In3 {

	@Override
	public void method1() {
		System.out.println("method1 called ");
	}

	@Override
	public void method3() {
		System.out.println("method3 called ");

	}

}

public class TestInterfDemo1 {

	public static void main(String[] args) {

		In3 i = new TestIn();

		i.method1();
		i.method2();
		i.method3();
		i.metho5();

	}

}
