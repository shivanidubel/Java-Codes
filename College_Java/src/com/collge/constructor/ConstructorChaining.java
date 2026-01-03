package com.collge.constructor;

//Local chaining Andf Constructor chaining 


class Empp {
	
	private	int empid;
	private String name;
	private int sal;
	
	
	public Empp(int empid, String name, int sal) {
		super();
		this.empid = empid;
		this.name = name;
		this.sal = sal;
	}
	public int getEmpid() {
		return empid;
	}
	public String getName() {
		return name;
	}
	public int getSal() {
		return sal;
	}
	
	public Empp() {
		
		this(101,"shiv",984692); //this method is used to call (current class constractor )
	}
	
	
}

public class ConstructorChaining {

	public static void main(String[] args) {
		
	Empp ee = new Empp();
	
	System.out.println("Employee ID : "+ee.getEmpid());
	System.out.println("Employee Name : "+ee.getName());

	System.out.println("Employee Salary : "+ee.getSal());


	}

}

//super Method is always the first line of a constructor regardless of weather programmer has explicitly return it or not ? 
//super method takes the control to the constructor of the direct parent class this is also known as constructor chaining .
//in other word  constructor chaining is the process of calling the constuctor of the direct a parent class 
// this method can we used to call the constructor of the same class this process of calling the constructor 
//both this methid as wll as super method have to the first line of a contsrctor hence inside a contutor we can either call this or super method