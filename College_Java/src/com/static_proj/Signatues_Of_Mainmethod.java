package com.static_proj;

public class Signatues_Of_Mainmethod {

 public static void main(String [] args) {
		// TODO Auto-generated method stub
	 
	 int[] arr= {1,2,3,4};
		
		System.out.println(" heloo");
		Signatues_Of_Mainmethod.main(arr);
		
		
}
    //main method overloading this is called ..yes we can overload main method

 

    public static void main (int [] args) {
 
	 System.out.println("main accepting integer type of array");
 
	}

 public static void main () {
	 
	 System.out.println("main accepting any argument");
 
	}
 
 public static void main (char a) {
	 
	 System.out.println("main accepting charecter input");
 
	}
 
}
  
//que) explain the main method in java 
//the main method in java is decleard as public so that the jvm can acsess it from even outside the class 
//the main method in java is declared as public so that the JVM can access it from even outside the class 
//the main method is declared as static so that the JVM can access it without creating an object of class
//the main method is declared as void because it doesn't any value to its caller(JVM)
//the main method doesn't return any value to the JVM because the JVM doesn't expect any value to be return also when the control returns to JVM the program has already terminated and hench the point of time there is no sense to expect any value
//the name main is allotted to method
//the main method also accept the string of argument ... this use to accept the command line arguments//




//also when the contril returns to jvm the program has already terminated and hence at this point of time  there is no sence for jvm to expect any value 
//main is a name allotted to the method 
//the main  method also accept a string of argument this is used too accept command line arguments.


//Que)---The Different signatures which is allowed for main method----

//static public  void main(String [] args)
//static public  void main(String args [])
//static public  void main(String... args )
//static public  void main
//final synchronized public static void main(String [] args)

//Que) Can we overload main method in java ??

// yes we can overload the main method in java but , jvm is going to call only such a main method which accepts a string array of arguments.