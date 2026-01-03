package com.college.inheritance;

public class Types_Methods_of_Inheritance {

	public static void main(String[] args) {
	
		Army a= new Army();
		Navy n= new Navy();
		AirForce af= new AirForce();
		
		System.out.println("<<<<<<<<<<<<<<< Army >>>>>>>>>>>>>>>>>");
		a.job();
		a.protect();
		a.Use_Tank();
		
		System.out.println("<<<<<<<<<<<<<<< Navy >>>>>>>>>>>>>>>>>");
        n.job();
        n.protect();
        n.Use_Ship();
   
		System.out.println("<<<<<<<<<<<<<<< Navy >>>>>>>>>>>>>>>>>");
		af.job();
        af.protect();
        af.Use_Jets();
	}
}

class SecurityForce{
	
	void job(){
		System.out.println(" to Protect Nation");
	          }
	
	public void protect() {
		
		System.out.println("protect country ");
		 
	 }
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

//topic: Types of method encounter during inheritance 

//1)Inherited method
//2)Overriden method/over modified 
//3)specialized method