package com.oops.inheritance;

public class TestInhDemo1 extends Object implements Cloneable {
	int id;
	String name;
	
	@Override
	public String toString() {
		return "Info ---> ID : " + id + " Name : " + name;
	}

	// Called by the garbage collector on an object when garbage collection
	// determines
//	that there are no more references to the object.
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalized called !!");
	}

	public static void main(String[] args) throws CloneNotSupportedException {

		TestInhDemo1 t1 = new TestInhDemo1();
		// Creates and returns a copy of this object.
		TestInhDemo1 t2 = (TestInhDemo1) t1.clone();
		System.out.println(t1);
		System.out.println(t2);
		
		System.out.println(t1.hashCode());
		System.out.println(t2.hashCode());
		
		int a = 0x2b2fa4f7;
		int b = 0x1dbd16a6;
		System.out.println(a);
		System.out.println(b);

		System.out.println(t1);
		System.out.println(t2);
		System.out.println(t1.equals(t2));// false

		TestInhDemo1 t3 = new TestInhDemo1();
		TestInhDemo1 t4 = new TestInhDemo1();
		t3 = t4;
//		Indicates whether some other object is "equal to" this one.
		System.out.println(t3.equals(t4));

		System.gc();

//		Returns the runtime class of this Object
//		to get Fully Qualified name : com.oops.inheritance.TestInhDemo1
		System.out.println(t1.getClass());
		
		System.out.println(t3.hashCode());
		System.out.println(t4.hashCode());
	}
}
