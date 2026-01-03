package com.college.string;

class Method_Overloading{
	
int add(int a, int b) {
	int sum =a+b;
	return sum;
}

float add(int a, float b) {
	return a+b;
}
	
float add( float a,int b) {
	return a+b;
}

double add(double a,double b) {
	return a+b;
	
}

double add(double a,double b, double c) {
	return a+b+c;
	
}

double add(float a,int b, double c) {
	return a+b+c;
	
}
}

public class Calculator_App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Method_Overloading mo= new Method_Overloading();
		
		System.out.println(mo.add(454.5, 686.5,7.0));
	}
	}
