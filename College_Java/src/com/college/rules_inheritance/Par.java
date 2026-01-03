package com.college.rules_inheritance;

public class Par {

	public static void main(String[] args) {
		P p=new P();
		System.out.println(p.disp());
	}    
   
}
	class P{

	 A disp() {
			A a= new A();
			return a;
		}
	 
	}
class C extends P{
	
	D disp(){
		D d= new D();
		return d;
	}
}

class A{
	
	
}

class D extends A{
	

}