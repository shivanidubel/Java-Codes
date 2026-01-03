package com.college.inheritance;

public class Cyclic_Inheritance_Rule6 {

	public static void main(String[] args) {
		Child6 c6= new Child6();
	}

}

class Parent6 extends Child6{
	
}

class Child6 extends Parent6{
	
}
////6- cyclic inheritance is not-permitted in java 
