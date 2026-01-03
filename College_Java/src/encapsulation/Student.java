package encapsulation;

import java.util.Scanner;

 class Student {

   private String name;
  private int age;
  private String gender;
   

public void setName(String n) {
	name = n;
}

public String getName() {
	return name;
}

public void setAge(int a) {
	age = a;
}
public int getAge() {
	return age;
}

public void setGender(String g) {
	gender = g;
}
public String getGender() {
	return gender;
} 
	
}

class StudentData{
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your Name :");
		String n= sc.next();
		
		System.out.print("Enter yur age :");
		int a=sc.nextInt();
		
		System.out.print("Enter your Gender: ");
		String g=sc.next();
		
		Student s = new Student();
		
		System.out.println("===================================");
		System.out.println("Your Details ");
		System.out.println("===================================");
		
		s.setName(n);
		System.out.println("Name:"+s.getName());
		
		s.setAge(a);
		System.out.println("Age:"+s.getAge());
		
		s.setGender(g);
		System.out.println("Gender:"+s.getGender());
			

	}
// we can create one setter method ; for many variables;
// but we have to create diff getters for each variables;
}