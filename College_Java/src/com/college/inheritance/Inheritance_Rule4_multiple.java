package com.college.inheritance;



class Parent_1{ 
	
	int a=10;
	public Parent_1()
	{
		System.out.println("this is parent constructor");
	}
	
}

class Parent_2{
	int b=20;
	
	public Parent_2(){
		System.out.println("this is parent constector");
	}
}

class Childd extends Parent_1, Parent_2{
	
	public Childd(){
	
	}
}
	
public class Inheritance_Rule4_multiple { // also called diamond shape PRoblem

	public static void main(String[] args) {
		
		
	}

}
