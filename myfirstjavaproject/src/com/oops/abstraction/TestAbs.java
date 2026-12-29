package com.oops.abstraction;

public abstract class TestAbs implements Interf1 {

	// abstract methods
	public abstract void method11();

	// no arg constructor
	TestAbs() {
		System.out.println("TestAbs noarg constructor called ");
	}

	// concrete or normal method
	public void method10() {
		System.out.println("Method 10");
	}

	// override methods
	@Override
	public void method1() {

	}

	@Override
	public void method2() {

	}

	@Override
	public void method3() {

	}

	@Override
	public void method4() {

	}

	@Override
	public void method5() {

	}

}
