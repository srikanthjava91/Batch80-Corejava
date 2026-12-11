package com.oops.inheritance;


interface In1{
	
}

//Implicit Single Inheritance 
class Animal  {

	void sound() {
		System.out.println("Every animal can sound !!");
	}

	void eat() {
		System.out.println("Animal's can eat veg & Non Veg");
	}
}

//Whenever two classes extends one class, will consider Hierarchical Inheritance 
//A class extends a class and also implements the interface will consider as 
//Hybrid Inheritance
class Horse extends Animal implements In1{

}

//One class extends another class will consider as Single Inheritance 
class Dog extends Animal {

	void sound() {
		System.out.println("Dog SOunds like Bow Bow !");
	}

}

//one class extends another class, that another class extends one more class will consider as 
//Muli-level Inheritance 
//NOte : In Java Multiple Inheritance is not possible 
//class BabyDog extends Dog, Horse {
//
//}


class BabyDog extends Dog {

}

public class TestInhDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		Dog d = new Dog();
		d.sound();
		d.eat();

		BabyDog b = new BabyDog();
		b.sound();
		b.eat();

		System.out.println("main method ended !!");
	}

}
