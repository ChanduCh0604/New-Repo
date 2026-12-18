package com.corejava;

public class Company {

	static String companyName = "Samsung";
//	static/ 
	int modelno;
	String Model;
	double price;
	int ram;
	
	static {
		System.out.println(" Sales ends Now");
	}
	
	{
		System.out.println(" Grab these with have high discount ......");
	}
	void show(){
		System.out.println("Model Number : "+modelno);
		System.out.println("Model  : "+Model);
		System.out.println("Price : "+price);
		System.out.println("Ram : "+ram);
	}
//	static void  show1(){
//		System.out.println("Model Number : "+modelno);
//		System.out.println("Model  : "+Model);
//		System.out.println("Price : "+price);
//		System.out.println("Ram : "+ram);
//	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Company c = new Company();
		System.out.println("---------------------------");
		c.modelno = 1001;
		c.Model = "Galaxy A55";
		c.price = 32999.00;
		c.ram = 8;
		c.show();
		System.out.println("---------------------------");
		Company c1 = new Company();
		c1.modelno = 1002;
		c1.Model = "Samsung s23";
		c1.price = 50000.00;
		c1.ram = 12;
		c1.show();
		System.out.println("---------------------------");
		Company c2 = new Company();
		c2.modelno = 1003;
		c2.Model = "Galaxy A22";
		c2.price = 14800.00;
		c2.ram = 4 ;
		c2.show();
		

	}

}
