package com.college.has_a_relationship;

public class Student_Has_A {

	public static void main(String[] args) {
	Student s =new Student();

	}

}

class Bike{
	

	String brand;
	int price;
	String color;
	

	public Bike(String brand, int price, String color) {
		super();
		this.brand = brand;
		this.price = price;
		this.color = color;
	}
	public String getBrand() {
		return brand;
	}
	public int getPrice() {
		return price;
	}
	public String getColor() {
		return color;
	}
	
   System.out.println(b.get);
	
}



class Student {
	
Heart h= new Heart("pumping", 69);
	
	void HasA( Bike b) {
		
		System.out.println(b.getBrand());
		System.out.println(b.getPrice());
		System.out.println(b.getColor());
	}
}

class Heart{
	
 String job;
double weight;

public Heart(String job, double weight) {
	super();
	this.job = job;
	this.weight = weight;
	
}

public String getJob() {
	return job;
}

public double getWeight() {
	return weight;
}

	
}


