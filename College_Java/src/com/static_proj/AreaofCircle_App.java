package com.static_proj;


class Circle{
	
	int r;
	static float pi=3.14f;
	
	public Circle(int r ) {
		
		this.r=r;
	
	}
	
	float disp() {
		float area= pi*r*r;
		return area;
		
	}
}

public class AreaofCircle_App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Circle c= new Circle(10);
		
             System.out.println(c.disp());
	}

}
