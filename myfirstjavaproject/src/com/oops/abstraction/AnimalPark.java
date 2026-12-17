package com.oops.abstraction;

public class AnimalPark {

	public static void main(String[] args) {
		System.out.println("Welcome to Animal Park !!");
		///Cannot instantiate the type Animal
		///cannot create object 
//		Animal a = new Animal();

		System.out.println("************DOg Object infi ***********");
		Animal d = new Dog();//up-casting -> abstraction -> Dynamic Method dispatch - overriding
		d.walk();
		d.sound();
		d.eat();
		
		System.out.println("*************Cat Object info **********");
		Animal c = new Cat();
		c.walk();
		c.eat();
		c.sound();
		System.out.println("*************Monkey Object info **********");
		Animal m = new Monkey();
		m.eat();
		m.sound();
		m.walk();
		
		//Anonymous class implements Animal 
		Animal a1 = new Animal() {

			@Override
			public void sound() {
				System.out.println("Kiukiu");
			}

			@Override
			public void eat() {
					System.out.println("hbshcjsvdkjc.las");
			}

			@Override
			public void walk() {
				System.out.println("dsvdfkjvhbdfkj");
			}
			
		};
		
		a1.eat();
		
	}

}
