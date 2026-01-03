package com.collge.constructor;

import java.util.Scanner;

class Employee {

	private int Emp_id;
	private String Emp_name;
	private float Salary;
	
	public Employee(int id, String name,float sal) {
	
		Emp_id = id;
		Emp_name = name;
		Salary = sal;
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

public class EmployeeApp{
	
	public static void main(String arg[]) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your Employee id :  ");
		int i=sc.nextInt();

		System.out.println("Enter Your name:  ");
		String n=sc.next();
		
		System.out.println("Enter Your Salary:  ");
        float s=sc.nextFloat();

	
		Employee emp= new Employee(i, n, s);
		
		System.out.println("============ Employee Details ========"); 
		System.out.println();
		
		System.out.println("Employee ID : "+emp.getEmp_id());
		System.out.println("Employee Name : "+emp.getEmp_name());

		System.out.println("Employee Salary : "+emp.getSalary());

	
	}
}

// every constructor has super method on his first line
// and this super() calls constructor of parent class