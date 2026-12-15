package com.oops.polymorphism;

public class TestPolyDemo4 {

	void main(String[] args) {
		System.out.println("main method started ");
		
		hello("srikanth");
//		hello(null);
		hello(10);
		
		
		System.out.println("main method ended ");
	}
	
	void hello(String s){
		System.out.println("String method called  " + s);
	}
	

	void hello(Integer s){
		System.out.println("Integer method called  " + s);
	}
	
	
	void hello(Object s){
		System.out.println("Object method called  " + s);
	}
	

}
