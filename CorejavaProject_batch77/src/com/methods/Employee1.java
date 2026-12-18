package com.methods;

public class Employee1 {

	String Ename;
	String CompanyName;
	double sal;
	void display() {
		System.out.println("Company Name : "+CompanyName);
		System.out.println("Employee Name : "+Ename);
		System.out.println("Employee Salary : "+sal);
	}
	Employee1(String Ename,String CompanyName,double sal) {
		this.Ename = Ename;
		this.CompanyName = CompanyName;
		this.sal = sal;
		display();
	}
	Employee1(){
		this("Reddy", "VVCube", 500000.05);
		System.out.println("nor arg called");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Employee1 = e1 = new Employee1();
//		Employee1 e1  = new Employee1("Chandu","Vcube",5000.0);
		Employee1 e2 = new Employee1();
	}

}
