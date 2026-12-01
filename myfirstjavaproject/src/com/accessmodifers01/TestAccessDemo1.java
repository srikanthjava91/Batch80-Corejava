package com.accessmodifers01;

//Illegal modifier for the class TestAccessDemo1; 
//only public,<default>, strictfp, abstract & final are permitted
public class TestAccessDemo1 {

	class TestIn {

	}

	// no-arg constructor with default scope
	public TestAccessDemo1() {
		System.out.println("no-arg constructor called ");
	}

//	The Blocks scope is class scope 
//	If the class is public blocks are public 
//	If the class is default blocks are default 
	{
		System.out.println("instance Block !!");
	}

	static {
		System.out.println("static Block ");
	}

//	------------private-------------------
	private int a1 = 18;
	private String name1 = "Virat";

	private void method1() {
		System.out.println("method1 called ");
	}

//	-----------default or undefined --------------------
	int a2 = 45;
	String name2 = "Rohit";

	void method2() {
		System.out.println("method2 called ");
	}

//	---------public ----------------------
	public int a3 = 7;
	public String name3 = "MSD";

	public void method3() {
		System.out.println("method3 called ");
	}

//	---------protected ----------------------
	protected int a4 = 1;
	protected String name4 = "Rahul";

	protected void method4() {
		System.out.println("method4 called ");
	}

	public static void main(String[] args) {
		System.out.println("main method started  fromTestAccessDemo1  ");

		TestAccessDemo1 t1 = new TestAccessDemo1();

		/// 	private data members can access within the class 		
		System.out.println(t1.a1);
		System.out.println(t1.name1);
		t1.method1();

		/// 	default data members can access within the class 		
		System.out.println(t1.a2);
		System.out.println(t1.name2);
		t1.method2();

		/// 	public data members can access within the class 		
		System.out.println(t1.a3);
		System.out.println(t1.name3);
		t1.method3();

		/// 	protected data members can access within the class 		
		System.out.println(t1.a4);
		System.out.println(t1.name4);
		t1.method4();

		System.out.println("main method ended from TestAccessDemo1");
	}
}
