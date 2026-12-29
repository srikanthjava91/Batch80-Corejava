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
		d.jump();
		d.sleep();
		///This static method of interface Animal can only be accessed as Animal.breath
//		d.breath();CE 
		Animal.breath();
		
		System.out.println("*************Cat Object info **********");
		Animal c = new Cat();
		c.walk();
		c.eat();
		c.sound();
		c.jump();
		c.sleep();
		Animal.breath();
		
		System.out.println("*************Monkey Object info **********");
		Animal m = new Monkey();
		m.eat();
		m.sound();
		m.walk();
		m.jump();
		m.sleep();
		Animal.breath();
		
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

			@Override
			public void run() {
				// TODO Auto-generated method stub
				
			}
			
		};
		
		a1.eat();
		
	}

}
