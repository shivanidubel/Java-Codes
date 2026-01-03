package com.college.inheritance;

//Multilevel  Inheritance:

class GrandParent{
	int a=10;
}


class Parentt extends GrandParent{
	int b=20;
}


class Child1 extends Parentt{
	
}


public class Multilevel_Rule5 {

	public static void main(String[] args) {
		
    Child1 c1= new Child1();
    System.out.println(c1.a);
    System.out.println(c1.b);

	}

}
