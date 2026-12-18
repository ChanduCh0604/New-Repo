package com.methods;
import java.util.*;

public class Grade {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your  Marks : ");
		double marks = sc.nextDouble();
		if(marks > 100  || marks < 0) {
			System.out.println("Invalid Marks....");
		}else if(marks <=100 && marks>=90) {
			System.out.println("Grade A");
		}
		else if(marks <90 && marks>=75) {
			System.out.println("Grade B");
			
		}
		else if(marks <75 && marks>=60) {
			System.out.println("Grade C");
		}
		else if(marks < 60 && marks>=40) {
			System.out.println("Grade D");
		}
		else {
			System.out.println("Fail andi meruu");
		}
		

	}

}
