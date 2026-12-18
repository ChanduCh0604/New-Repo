package com.methods;

import java.util.*;

public class Timing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your time : ");
		double time = sc.nextDouble();
		
		if(time >24 && time <0) {
			System.out.println("Invalid time");
		}
		if(time >=5 && time <=6) {
			System.out.println("Good Morning");
		}else if(time >6&& time<=8) {
			System.out.println("Tiffin time");
		}else if(time >8&& time<=12) {
			System.out.println("Class Time");
		}else if(time >12&& time<=13) {
			System.out.println("hungry time");
		}else if(time >13 && time<=14) {
			System.out.println("lunch time");
		}else if(time >14&& time<=17) {
			System.out.println("Practice time");
		}else if(time >17&& time<=18) {
			System.out.println("Break time");
		}else if(time >18&& time<=20) {
			System.out.println("soft skills time");
		}else {
			System.out.println("eat and sleep");
		}

	}

}
