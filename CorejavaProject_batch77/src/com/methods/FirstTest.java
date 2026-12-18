package com.methods;

public class FirstTest {

	int stid = 101;
	String Sname="Chandu";
	static String collegeName="KLU";
	String branchname="CSE";
	 void show() {
		System.out.println("College Name : "+collegeName);
		System.out.println("Student Name : "+Sname);
		System.out.println("Student ID : "+stid);
		System.out.println("Student Branch : "+branchname);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirstTest f = new FirstTest();
		f.show();
	}

}
