package com.college.has_a_relationship;

public class ParenttApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Child c= new Child();
		c.disp();
	}

}

class Parent{
	int x=20;
	
	void disp() {
		System.out.println("PArent method");
	}
}

class Child extends Parent{
	
	int x=20;
	
	void disp() {
		super.disp();
		System.out.println("child method");
	}
	
}
//the super keyword refers to the direct paprent class
// if child class has instance variable whose name is same as an instance variable present in the parent class in such a case the verable of the child class will be given the reference .
// how ever if we want to ascces the varibale present inthe parentclass we can use super keyword.

// this(); this keyword , super (); super keyword;
// class method variable;
// we we declare the variable as final we will not able to modify it .
//ex.

