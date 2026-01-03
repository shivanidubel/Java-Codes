package com.college.inheritance;

//the constructor of a class also do not participate in inheritance however the parent class constructor is called because of constructor chaining 
public class Inheritance_Rule3 {

	public static void main(String[] args) {
    Child3 c3= new Child3();
		
	}

}

class Parent3{
 public Parent3() {
	 System.out.println("Parent Constructor");
	 
 }
}

class Child3 extends Parent3{
	public Child3() {
		System.out.println("Child Constructor");
	}
	
}