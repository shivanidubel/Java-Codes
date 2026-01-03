package com.college.inheritance;

public class Inheritance7 {

	public static void main(String[] args) {
    Child7 c7 =new Child7(100,99);
    System.out.println(c7.a+" "+c7.b);
	}

}

class Parent7{
	
	int a;
	int b;
	
	public Parent7() {
		this(99,99);
		a=20;
		b=30;
		System.out.println("zero");
	}
	
	public Parent7(int a ,int b) {
		this.a=a;
		this.b=b;
		System.out.println("2 parameter");
	}
	
}
class Child7 extends Parent7{
	
	public Child7() {
		a=30;
		b=40;
		System.out.println("zero child");
	}
	
	public Child7(int a, int b) {
		this();
		this.a=a;
		this.b=b;
		System.out.println("c child");
		
}
}