package com.college.Rule5;

public class BirdApp {

	public static void main(String[] args) {
		
		
	}
	
	static void duty(Bird b) {
		
         b.fly();
         b.eat();
		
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

class VegSparrow extends Sparrow{
	
	void eat() {
		System.out.println("veg sparrow eat grains");
		
	}
	
}

class NonVegSparrow extends Sparrow {

	void eat() {
		System.out.println("veg sparrow eat wam");
		
	}

}

