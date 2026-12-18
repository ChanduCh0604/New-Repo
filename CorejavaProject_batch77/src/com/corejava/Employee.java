package com.corejava;

public class Employee {

	int empid;
	String ename;
	float sal;
	int yearofexp;
	char grade;
	
	String Permanentstatus;
	{
		System.out.println("------------------Employee Details----------------");
	}
	void display() {
		System.out.println("Emp ID : "+empid);
		System.out.println("Emp Name : "+ename);
		System.out.println("Emp Sal : "+sal);
		System.out.println("Emp Experinece : "+yearofexp);
		System.out.println("Emp grade : "+grade);
		System.out.println("Emp Status : "+Permanentstatus);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee e = new Employee();
		e.empid = 001;
		e.ename = "Chandu";
		e.sal = 30000.47f;
		e.yearofexp = 2;
		e.grade='A';
		e.Permanentstatus= "active";
		e.display();
		Employee e1 = new Employee();
		e1.empid = 002;
		e1.ename = "Deepak";
		e1.sal = 30000.46f;
		e1.yearofexp = 2;
		e1.grade='S';
		e1.Permanentstatus= "in active";
		e1.display();
		Employee e2 = new Employee();
		e2.empid = 003;
		e2.ename = "Jashu";
		e2.sal = 30000.46f;
		e2.yearofexp = 2;
		e2.grade='C';
		e2.Permanentstatus= "active";
		e2.display();
		
	}

}
