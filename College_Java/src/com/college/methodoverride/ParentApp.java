package com.college.methodoverride;

public class ParentApp {

	public static void main(String[] args) {
 
		Parent p = new Parent();
		 
		p.disp();
		
		Child c = new Child();
		
		c.disp();
		
		Parent p1 = new Child();
		
		p1.disp();
		
	}

}

class Parent{
	
	void disp() {
		
		System.out.println("this is parent");
	}
	
}


class Child extends Parent{
	
	void disp() {
		System.out.println("this is child");
		
	}
}

//method overriding also known as runtime  polymorphism or late binding or dynamic method dispatch or dynamic binding .
