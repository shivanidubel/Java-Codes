package com.college.inheritance;

class player{
	
	 String name;
	 int age;
	 String mom;
	 int bs=57;
	 String country;

	}

class Football extends player{
	
     int goals;
     
 
}
	
	
class Cricket extends Football{
	
	int centuries;
	
}
	


public class Inheritance{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
       Football f = new Football();
       Cricket c = new Cricket();
       
      System.out.println(f.age);
      
      

	}

}
// inheritance is a parading if object oriented programming in which a class known as child class acquires the properties and behaviour of anther class
//inheritance can achieve achieve by using the extends keyword 
//inheritance is java is known as "IS-A" relationship.
//inheritance promotes code reusability and hence saves allot of software development time


//Rules-

//1-if a class extends to another class it will acquire all the properties and behaviours of the parent class 
//2-the private members of the class does not participate in inheritance
//3-the constructor of a class also do not participate in inheritance however the parent class constructor is called because of constructor chaining 
//4-Multiple-inheritance is not allowed in java this is because ambiguity issue might arise and the diamond shape problem is also exist
//-in java class can extend to only a single class.
//5- although multiple inheritance is not allowed in java , multilevel inheritance is allowed.
//6- cyclic inheritance is not-permitted in java 

//Topic - how constructor behave in case of inheritance:

//topic: Types of method encounter during inheritance 

//1)Inherited method
//2)Overriden method/over modified 
//3)specialized method
