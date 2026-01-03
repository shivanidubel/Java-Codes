package com.static_proj;

public class Use_Of_Static_Block { // it will compile without main method but not run without Main method

	public static void main(String[] args) {
		
		
		
		
		System.out.println("1.pce");
	}	
		static {   
			System.out.println("2.Static Block");
		}
}

//--------------- use of static Block --------------
//stati
//a static block can be used to initialized static variables.
// static can also be used to execute such lines of code which must execute before the -Main method-

// que) why is the main method declared as static?
// static method can be called directly by using the class name 
// jvm calls the main method 
// to ensure that jvm can call the main method without the un-neccesary step of creating object we declare the main  method as static, but if static is not preset in all main method than the jvm has to create an object and that is un-necessary step .  


// command line argument given to java program from command prompt.
// the command line argument are collected by the (run time) dynamic array.
//dynamic array of string defined in the main method 


// que) explain the main method in java 
//the main method in java is decleard as public so that the jvm can acsess it from even outside the class 





//also when the contril returns to jvm the program has already terminated and hence at this point of time  there is no sence for jvm to expect any value 
//main is a name allotted to the method 
//the main  method also accept a string of argument this is used too accept command line arguments.


//---the Different signatures which is allowed for main method----