package com.static_proj;


class Static_Demo{
	static int a;
	static int b;
	

static{
	
    a=100;
    b=200;

}

static void disp() {
	System.out.println(a);
	System.out.println(b);
}

int x;
int y;

{
	a=300;
	b=400;
	x=500;
	y=600;
}
void disp2() {
	System.out.println(a);
	System.out.println(b);
	System.out.println(x);
	System.out.println(y);
}
}

public class Static_Main {
	
public static void main(String args[]) {
	
	Static_Demo.disp();
	
	Static_Demo sd= new Static_Demo();
	
	sd.disp2();
	
}
	
}

//static variable
//static method
//static block

//instance variable
//instance method 
//instance block

//a Static variable can be  access from static method , static block , instance method, as ,well as instance block
// instance variable can we access from a instance method as well as instance block.
//instance method cannot be access from static method or static block 


//....FLOW OF JAVA PROGRAM ..... 

//operating sys will load the JVM to the stack segment.
//THE class loader will load all the static components including static variables, block , aswell as static methods on the static segments
//now static variables will be assign memory as well as default values .
//now static block shall be executed.
// the jvm call the main method nd rest of the program flow will go as specified memory .
//Note- an instance block is called after object creation but before constructor called .
//satic method can be called directly by using class name .


//que- why we cannot ascces instance variable inside a static method or static block ?


