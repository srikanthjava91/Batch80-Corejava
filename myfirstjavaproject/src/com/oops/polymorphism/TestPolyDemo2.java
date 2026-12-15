package com.oops.polymorphism;

//byte short int long float double 
//MOL means, Same name with different type of parameters in a same class.
public class TestPolyDemo2 {

	void main() {
		System.out.println("main method started ");
		add();

		add(10);

		System.out.println("main method ended ");
	}

	void add() {
		System.out.println("no arg add method called ");
	}

	///the below code compile time error.
	///MOL is not depending on return type,
	///SO, in class we should not have same method name + same parameters 
	///MOL Rules: 
	///1) Method signature should be different.
	///	- Parameters should not be same,
	///	- Number parameters should not be same,
	///- order of the Parameters should not be same
	///
	///2) Method return type is not part of MOL.
	///
	///3) Access modifiers can be anything for MOL.
	///
	///4) private methods can overload.
	///
	///5) static methods can overload.
	///
	///6) abstract methods can overload.
	///
	///7) We can throws Exception for any of the MOL methods,it''s not mandate for  remaining methods.
	///
	///8) final methods can overload.
	///
	///9) In Parent class we have a method name called void hello(String args)
	/// 	and Child class also have the same method with different parameters hello(int args)
	///		will consider this also a MOL.
	///
	///10) main method can overload but if main is static we cannot override.
	///
//	int add() {
//		System.out.println("no arg add method called ");
//		return 100;
//	}

//	void add(int i) {
//		System.out.println("int arg add method called ");
//	}

//	void add(long i) {
//		System.out.println("long arg add method called ");
//	}

//	void add(float f) {
//		System.out.println("float arg method called ");
//	}

	void add(double d) {
		System.out.println("double arg method called ");
	}

}
