package com.collge.constructor;

class Employee1 extends Object{
	
	private int emp_id;
	private String emp_name;
	private int emp_salary;
	
	public Employee1(int emp_id,String emp_name,int emp_salary){
		super();
		
		this.emp_id=emp_id;
		this.emp_name=emp_name;
		this.emp_salary=emp_salary;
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
public class ObjectClass extends Object {

	public static void main(String[] args) {
		
		Employee1 e=new Employee1(101,"shivani",10000000);
		
		System.out.println("Empolyee Id is:-"+e.getId());
		System.out.println("Employee name is:-"+e.getName());
		System.out.println("Employee Salary is:-"+e.getSalary());

		
		// the parent class of all this class in the java is the object class
		// if a programmer does not explicitly extend to object class the complier will do so
		// the first statement inside the constructor is a called to the super()
		// super method can be called by the programmer or else it will be implicitly add by the complier
		// the super method takes the control to the constructor of the direct parent class
		// it is the object class constructor which is responsible or initialize the instance variable of the child class
	}

}


// in the above problem the compiler will look for such a constructor which does not except any argument but there no such constructor present in our class and hence we are going to get a compile time error
// only and only if the programmer has not define the a constructor in the class the compiler will add zero parameterize constructor
// such a constructor which is provided by the constructor was not provided by the programmer is known as default constructor