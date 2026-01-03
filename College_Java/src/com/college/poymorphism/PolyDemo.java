package com.college.poymorphism;

public class PolyDemo {

	public static void main(String[] args) {

		

	JavaTrainer j = new JavaTrainer();
		j.teach();

	AptiTrainer a = new AptiTrainer();
		a.teach();

	TestingTrainer t = new TestingTrainer();
		t.teach();
		
	}

}

class Trainer{
	void teach() {
		System.out.println("this is trainer");
	}
}

class JavaTrainer extends Trainer{

	void teach() {   // overiden
		
		System.out.println("this is java Trainer");
	}
}

class AptiTrainer extends Trainer{
	
	void teach() {
		System.out.println("this is apti trainer");
	}
}

class TestingTrainer extends Trainer{
	void teach() {
		System.out.println("this is testing trainer");
	}
}
// polymorphism is a paradigm of object oriented programming which enables a component of class to behave on multiple ways or exist in multiple forms ths component of class might refers to a variable or a method
//the biggest advantange of polymorphism is that is provide code flexibility as well as code reduction
// in the above program polymorphism could not achieve because of tight coupling it refers to a process of a child type reference referring to a child type object
// Also in the above program three reference are calling one teach method each that is jt is calling teach method
// at is calling method of teach method
// tt is calling method of teach method
// this is three is to three and one is to three
//therefore polymorphism does not exist in above programm

//is polymorshsm has to be achieve we must achieve loose coupling 
//loose coupling refers to the process of a parent type reference refering to a child type object