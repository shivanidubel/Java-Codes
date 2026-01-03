package com.college.inheritance;

//the private members of the class does not participate in inheritance

class Parent2{
	
	private int c=10;     //the private members of the class does not participate in inheritance
	        int d=20;
	        
	private void disp() {
		System.out.println(c);
		System.out.println(d);
		
	}
	
}

class Child2 extends Parent2{
	
}


public class Inheritance_Rule2 {

	public static void main(String[] args) {
		
		Child2 c2= new Child2();
		System.out.println(c2.c);
		System.out.println("-----------------------------");
		c.disp();

	
	}

}
