package com.collge.constructor;

import java.util.Scanner;

class Emp{

	private int Emp_id;
	private String Emp_name;
	private float Salary;
	
	public Emp(int Emp_id, String Emp_name, float Salary) {
		
		this.Emp_id = Emp_id;
		this.Emp_name = Emp_name;
		this.Salary = Salary;
	}

	public int getEmp_id() {
		return Emp_id;
	}

	public String getEmp_name() {
		return Emp_name;
	}

	public float getSalary() {
		return Salary;
	}
}

public class ShadowingProblem {

	public static void main(String[] args) {
		
    Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your Employee id :  ");
		int i=sc.nextInt();

		System.out.println("Enter Your name:  ");
		String n=sc.next();
		
		System.out.println("Enter Your Salary:  ");
        float s=sc.nextFloat();
	
		Emp e= new Emp(i, n, s);
		
		System.out.println("============ Employee Details ========"); 
		System.out.println();
		
		System.out.println("Employee ID : "+e.getEmp_id());
		System.out.println("Employee Name : "+e.getEmp_name());

		System.out.println("Employee Salary : "+e.getSalary());

		
	}

	}
// What is shadowing problem 
// according to industry standards the name of the local variable inside a setter method must be same as the name of instance variable 
// but when we do this the modification of values are not reflected in the instance variable
// this is because the JVM is not able to differentiate between the local variable and the instance variable
// as a result all the modification are basically happening on the local variable themselves
// it appears that local variable are shadowing the instance variable and hence the above problem is shadowing problem

