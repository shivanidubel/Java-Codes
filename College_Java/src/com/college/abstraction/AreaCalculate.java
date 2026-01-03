package com.college.abstraction;


import java.util.Scanner;

public class AreaCalculate {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
		

		
		System.out.print("Enter value of radius : ");
		int r = sc.nextInt();   
		
		disp(new Circle(r, r));
		
		System.out.print("Enter value of base: ");
		int b = sc.nextInt(); 
		
		System.out.print("Enter value of height:");
		int h = sc.nextInt(); 
		
		disp(new Triangle(h, h));
		
		System.out.println("Enter the value of area : ");
		int a= sc.nextInt();
		
		disp(new Square(a));
	}

	static void  disp(Shape s) {
		s.findarea();
		s.disparea();
	}
}

abstract class Shape{
	
	abstract void findarea();
	abstract void disparea();
	
	static float pi=(float) 3.14;
	double area;
}

class Circle extends Shape{
	float r;
	
	
	public Circle(float r, float area) {
		super();
		this.r = r;
		
	}
	
	public float getR() {
		return r;
	}

	@Override
	void findarea() {
		 area= (pi*r*r);
		
	}
	@Override
	void disparea() {
		System.out.println("Area of Circle = "+area);
		
	}
}

class Triangle extends Shape{
	
	static float half=(float) 0.5;
     int b;
     int h;
     
    
	public Triangle(int b, int h) {
		super();
		this.b = b;
		this.h = h;
	}
	
	

	public static float getHalf() {
		return half;
	}

	public int getB() {
		return b;
	}



	public int getH() {
		return h;
	}

	@Override
	void findarea() {
		area= half*b*h;
	
	}

	@Override
	void disparea() {
    System.out.println("Area of Triangle: "+area);
		
	}
	      
}

class Square extends Shape{

	int a;
	
	public Square(int a) {
		super();
		this.a = a;
	}

	public int getA() {
		return a;
	}

	@Override
	void findarea() {
		area=a*a;
	}

	@Override
	void disparea() {
		System.out.println("Area of square =" +area);
		
	}

	
	
}

//we cant instantiate an abstract class 
