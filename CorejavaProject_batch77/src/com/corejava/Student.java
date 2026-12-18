package com.corejava;


class Student1{
	String name;
	int age;
	int admission_year;
	int rollnumber;
	long mobileNumber;
	float attend_percentage;
	int total_fees;
	char grade;
	String status;
	long Student_id;
	int fee_paid;
	{
		System.out.println("------------------------Student Details------------------------");
	}
	void display() {
		System.out.println("Student Name : "+name);
		System.out.println("Student Age : "+age);
		System.out.println("Admission Year : "+admission_year);
		System.out.println("Roll Number : "+rollnumber);
		System.out.println("Mobile Number : "+mobileNumber);
		System.out.println("Attendence Percentage(%) : "+attend_percentage);
		System.out.println("Total Fees : "+total_fees);
		System.out.println("Grade : "+grade);
		System.out.println("Pass/Fail Status : "+status);
		System.out.println("Student Id(10 digit) : "+Student_id);
		System.out.println("Feepaid  : "+fee_paid);
	}
}
public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student1 s = new Student1();
		s.name= "Chandu";
		s.age = 20;
		s.admission_year = 2022;
		s.rollnumber=123654;
		s.mobileNumber = 9849413976l;
		s.attend_percentage = 85.5f;
		s.total_fees = 100000;
		s.grade = 'A';
		s.status = "Pass";
		s.Student_id = 2200032362l;
		s.fee_paid=80000;
		s.display();
		
	}

}
