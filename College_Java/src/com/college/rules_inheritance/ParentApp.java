package com.college.rules_inheritance;

public class ParentApp {

	public static void main(String[] args) {
      Child c= new Child();
      c.disp();
    		  }
}

class Parent{
	
 void disp() {
		System.out.println(" This is parent method");
	}
}
class Child {
	int disp() {
		System.out.println("This is Child method");
	}
}

//rules of inheritance:
//1)-while overriding the method in child class we must use an access specifier provide the same visibility or more visibility 
//2)-while overriding a method the return type of the method in the child class must be same as the corresponding method in parent .
//3)-the Overriden methodns in the child class have a diffrent return type as compare to parent class method provided that the return tyoe share is a relationship also known as co-varient return type
//in te real world along with IS-A relationship 
//HAS-A relation ship has two type 
//1.Aggrigation 2. Composition
//in the aggrigation objevt is not completely dependent upon the main object hence if we destroy the main object the aggregate object will still exist.
