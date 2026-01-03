package com.college.has_a_relationship;

public class Studentmain {
	public static void main(String[] args) {
		
	Student s=new Student();
		
		System.out.println(s.h.getJob());
		System.out.println(s.h.getWeight());
		
	}
	}

class Heartt{
	private String job;
	private int weight;
	public Heartt(String job, int weight) {
		super();
		this.job = job;
		this.weight = weight;
	}
	public String getJob() {
		return job;
	}
	public int getWeight() {
		return weight;
	}
}

class Brain{
	private String job;
	private int weight;
	public Brain(String job, int weight) {
		super();
		this.job = job;
		this.weight = weight;
	}
	public String getJob() {
		return job;
	}
	public int getWeight() {
		return weight;
	}
	
	
}

class Bikee{
	private int speed;
	private String brand;
	public Bikee(int speed, String brand) {
		super();
		this.speed = speed;
		this.brand = brand;
	}
	public int getSpeed() {
		return speed;
	}
	public String getBrand() {
		return brand;
	}
}

class Bookk{
	private String name;
	private int price;
	public Bookk(String name, int price) {
		super();
		this.name = name;
		this.price = price;
	}
	public String getName() {
		return name;
	}
	public int getPrice() {
		return price;
	}
}

class Student1{
	Heartt h1=new Heartt("bit",6);
	Brain c=new Brain("smart",3);
	
	void disp(Bikee b1) {
		System.out.println(b1.getSpeed());
		System.out.println(b1.getBrand());
	}
	
	void disp1(Bookk b) {
		System.out.println(b.getName());
		System.out.println(b.getPrice());
	}
	
}
