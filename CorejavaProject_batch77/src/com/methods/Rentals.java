package com.methods;
import java.util.*;
public class Rentals {
//	int days;
	{
		System.out.println("-------------------Welcome to the Rentals-------------------");
	}
	String CompanyName() {
		return "Rentals Company";
	}
	static double rentperday() {
		return 1500;
	}
	double basecost(int days) {
		double noofdaysrented = rentperday() * days;
//		System.out.println("rented days amount  : "+noofdaysrented);
		return noofdaysrented;
	}
	static double insurence() {
		return 500;
	}
	double totalcost(int days) {
		double basecost = 	basecost(days) + insurence();
		return basecost;
	}
	
	public static void maipan(String[] args) {
		// TODO Auto-generated method stub
		Rentals r = new Rentals();
		Scanner sc = new Scanner(System.in);
		System.out.println(r.CompanyName());
		System.out.println("Enter no of days you rented : ");
		System.out.println("Your rent per day : "+rentperday());
		System.out.println("Your rent for days: "+r.basecost(5));
		System.out.println("YouR Insurence : "+insurence());
		System.out.println("This is the total amount with intrest : "+r.totalcost(5));
	}

}
