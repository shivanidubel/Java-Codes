package com.college.abstraction;

public class Abstraction {

	public static void main(String[] args) {
		
		
		
		
		System.out.println("<<<<<<<<<<<<<<< Army >>>>>>>>>>>>>>>>>");
		duty(new Army());
		System.out.println();
		
		System.out.println("<<<<<<<<<<<<<<< Navy >>>>>>>>>>>>>>>>>");
		duty(new Navy());
       System.out.println();
   
		System.out.println("<<<<<<<<<<<<<<< Navy >>>>>>>>>>>>>>>>>");
		duty( new AirForce());
		System.out.println();
	}
	
	static void duty(SecurityForce sf)
	{
		sf.protect();
	}
}


abstract class SecurityForce{
	
	abstract void protect() ;
}

class Army extends SecurityForce{

	public void protect() {
		
		System.out.println("protect land ");
		 
	 }
   public void Use_Tank() {
	 System.out.println("uses tank in army");
                    }
	
}

class Navy extends SecurityForce{
   
	public void protect() {
		
		System.out.println("protect Ocen");
		 
	 }
	public void Use_Ship(){
		
		System.out.println("uses ship in navy");
}

}
class AirForce extends SecurityForce{
 
	public void protect() {
		
		System.out.println("protect sky ");
		 
	 }
	
	public void Use_Jets() {
		
		System.out.println("uses jets in navy");
	
}
}


//in the above example the protect methof of securityforce class shall always be overriden by the child classes hence there is no need of the methods in the securityforce class (Parent)
// but igf we try to remove method from the child class the corresponding method of the child class will become specialised as a parent reference cannot acces the specialized method as aparent class so that we will not be able to achieve benefits of polymorphism
// to overcome the problem in the above program we use abstraction ..
//such methods which have only signatures and not the body are known as incomplete mehod or abstract method 
//to declare a method as abstract we must use abstract keyword
//in java if a class has even a single abstract method the class itself must be declare as abstract 
// the biggest advantage of having abstract method is that there is no body hence less memory is occupied 
// the corresponding method in child class  remains overriden hence the benefits of polymorphism could still be achieve