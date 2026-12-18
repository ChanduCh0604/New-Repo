package com.methods;
import java.util.Scanner;

public class Employee {

	{
		System.out.println("------------Company Employee Details------------");
	}
	void EmpName(String ename) {
		System.out.println("Employee Name : "+ename);
	}
	void EmpId(int eid) {
		System.out.println("Employee ID : "+eid);
	}
	static void Depat(String Dept) {
		System.out.println("Employee Department : "+Dept);
	}
	void Salary(double sal) {
		System.out.println("Employee Salary : "+sal);
	}
	void Experience(float exp) {
		System.out.println("Employee Experinece : "+exp);
	}
	static String CompanyName = "VCUBE";
	void Company() {
		System.out.println("Company Name : "+CompanyName);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Employee e = new Employee();
		e.Company();
		System.out.println("Enter Employee Name :");
		String s = sc.next();
		System.out.println("Enter Employee ID :");
		int id = sc.nextInt();
		System.out.println("Enter Employee Department :");
		String s1 = sc.next();
		System.out.println("Enter Employee Salary :");
		double d = sc.nextDouble();
		System.out.println("Enter Employee Experience :");
		Float f = sc.nextFloat();
		e.EmpName(s);
		e.EmpId(id);
		Depat(s1);
		e.Salary(d);
		e.Experience(f);
		
		
		
	}

}
