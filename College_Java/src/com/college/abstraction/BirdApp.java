package com.college.abstraction;

public class BirdApp {

	public static void main(String[] args) {
//	Sparrow s= new Sparrow(); we cant instantiate class

	}

}

abstract class Bird{
	abstract void fly();
	abstract void eat();
}
class Sparrow extends Bird{
	
	void fly() {
		
		System.out.println("sparrow is flying");
	}
}
//Rules of Inheritance and abstraction.
//1.we can't instantiate an abstract class.
//2. an abstract may be or may not have abstract method.
//3. A child class inheriting from an abstract must implement override the abstract method present in the parent class
//4. if a child only partial implementt the method of an abstract class the child itself should also be declared  as abstract
