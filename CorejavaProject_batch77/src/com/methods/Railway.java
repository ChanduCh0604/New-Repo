package com.methods;

import java.util.*;

public class Railway {

	static Scanner sc = new Scanner(System.in);
	String passengerName;
	int age;
	String source;
	String destination;

	Railway() {
		System.out.println("Enter Your Name : ");
		this(sc.next());
	}
	Railway(String passengerName) {

		System.out.println("Enter Your Age : ");
		this(passengerName, sc.nextInt());
	}

	Railway(String passengerName, int age) {

		System.out.println("Enter Your Source : ");
		this(passengerName, age, sc.next());
	}

	Railway(String passengerName, int age, String source) {

		System.out.println("Enter Your Destination : ");
		this(passengerName, age, source, sc.next());
	}
	Railway(String passengerName, int age, String source, String destination) {

		this.passengerName = passengerName;
		this.age = age;
		this.source = source;
		this.destination = destination;		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Railway r = new Railway();
		Ticket t = new Ticket();
//		t.bookTicket();
		t.BookingDetails();
	}
}
class Ticket extends Railway{
	int nooftickets;
	Ticket() {
		super();
		System.out.println("Enter No of Tickets : ");
		nooftickets = sc.nextInt();
	}
	
	void bookTicket() {
		int x = nooftickets * 500;
		System.out.println("Total Ticket Price : "+x);
	}
	void BookingDetails() {
		System.out.println("-------------------Booking Success--------------------");
		System.out.println("Passenger Name : " + passengerName);
		System.out.println("Passenger Age : " + age);
		System.out.println("Passenger Source : " + source);
		System.out.println("Passenger Destination : " + destination);
//		System.out.println("Ticket Price : ");
		bookTicket();
	}
	
}
