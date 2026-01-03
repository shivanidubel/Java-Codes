package com.collge.constructor;

class Employee2 extends Object{
	
	private int emp_id;
	private String emp_name;
	private int emp_salary;
	
	public Employee2(int emp_id,String emp_name,int emp_salary){
		super();
		
		this.emp_id=emp_id;
		this.emp_name=emp_name;
		this.emp_salary=emp_salary;
	}
	
	public Employee2() {
		super();
	}
	
	public int getId() {
		return emp_id;
	}
	
	public String getName() {
		return emp_name;
	}
	
	public int getSalary() {
		return emp_salary;
	}
	
}

public class ConstructorOverLoading {

	public static void main(String[] args) {

		Employee2 e=new Employee2(101,"shivani",10000000);
		
		System.out.println("Empolyee Id is:-"+e.getId());
		System.out.println("Employee name is:-"+e.getName());
		System.out.println("Employee Salary is:-"+e.getSalary());
		
		Employee2 e1=new Employee2();
		
		System.out.println("Empolyee Id is:-"+e1.getId());
		System.out.println("Employee name is:-"+e1.getName());
		System.out.println("Employee Salary is:-"+e1.getSalary());
		
	}

}
