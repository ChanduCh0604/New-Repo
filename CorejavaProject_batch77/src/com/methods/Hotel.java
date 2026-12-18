package com.methods;

import java.util.Scanner;

public class Hotel {

	String roomType;
	double roomPrice;
	int noofDays;
	double roomCost;
	double foodCharges;

	Hotel() {
		this("");
		
	}
	Hotel(String roomType){
		this(roomType,0);
	}
	Hotel(String roomType,double roomPrice) {
		this(roomType,roomPrice,0);	
	}
	Hotel(String roomType,double roomPrice,int noofDays) {
		this(roomType,roomPrice,0,0);
	}
	 Hotel(String roomType, double roomPrice, int noofDays, double foodCharges) {
		this.roomType = roomType;
		this.roomPrice = roomPrice;
		this.noofDays = noofDays;
		this.foodCharges = foodCharges;
		
		roomCost = roomPrice * noofDays;
		double bill = roomCost + foodCharges;
		System.out.println("Room Type : "+roomType);
		System.out.println("Room Price : "+roomPrice);
		System.out.println("No of days : "+noofDays);
		System.out.println("No of days : "+roomCost);
		System.out.println("Food Charges : "+foodCharges);
		System.out.println("Final Bill : "+bill);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Room Type : ");
		String roomType = sc.next();
		System.out.println("Enter No of Days : ");
		int noofDays = sc.nextInt();
		System.out.println("Enter Room Price : ");
		double roomPrice = sc.nextDouble();
		System.out.println("Enter food Charges : ");
		double foodCharges = sc.nextDouble();
		 
		Hotel h = new Hotel(roomType,roomPrice,noofDays,foodCharges);
	}

}
