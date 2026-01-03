package com.collge.constructor;

//Flowof_this_Method

class Company{
	
	private int id;
	private String name;
	private int sal;
	
	public Company(){
		
		this(101,"shiv",4166522);
		System.out.println("0 parameterized Const is called");
		
	}
	
    public Company(int id){
		
		System.out.println("1");
		
	}
	
	
	public Company(int id, String name, int sal) {
		this(101,"shiv");
		System.out.println("3");
	}
	
  public Company(int id,String name){
		
		this(101);
		
		System.out.println("2");
		
	}
	
}

public class LocalChaining {

	public static void main(String[] args) {
		
		Company c=new Company();
		
	}

}
