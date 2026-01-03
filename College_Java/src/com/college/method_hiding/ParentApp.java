package com.college.method_hiding;

public class ParentApp {

	public static void main(String[] args) {
		
		Parent p = new Parent();
		p.disp();
		
		Child c = new Child();
		c.disp();
		
		Parent p1= new Child();
		p1.disp();
		
	}

}

class Parent {
	
	static void disp(){
		
		System.out.println("this is parent");
		
	}
	
}
class Child extends Parent{
	
	static void disp(){
		System.out.println("this is child");

	}
	
}

//foer method hiding to exist static method must be present .
//method resolution is decided during compilation time based upon the type of class.
// method hiding is knnown as compile time poymorphism or early binding.