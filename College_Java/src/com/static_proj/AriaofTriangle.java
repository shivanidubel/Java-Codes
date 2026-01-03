package com.static_proj;



class Triangle{
	
	
	int base;
	int height;
	static float half=0.5f;
	
	public Triangle(int base, int height)
	{
		this.base=base;
		this.height=height;
	}
	
	float disp(){
		
		 float area=half*base*height;
		return area;
	}
}

public class AriaofTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Triangle t=new Triangle(20, 50);
		
	System.out.println(t.disp());	

	}

}
