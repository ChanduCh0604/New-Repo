package com.methods;

import java.util.*;

public class CaseStudy {

	static Scanner sc = new Scanner(System.in);
	String Product_name;
	double price;
	int quantity;

	public CaseStudy() {
		// TODO Auto-generated constructor stub
	}
	CaseStudy(String product_name, double price, int quantity) {
		super();
		this.Product_name = product_name;
		this.price = price;
		this.quantity = quantity;
	}

	void ShoppingCart() {
		System.out.println("Enter no of products : ");
		int n = sc.nextInt();
		double total=0;
		double finalbill=0;
		for (int i = 1; i <= n; i++) {
			
			System.out.println("Welcome to Shopping cart Fill your Product  "+i+" details");
			sc.nextLine();
			System.out.println("Enter Your Product Name : " );
			Product_name = sc.nextLine();
			System.out.println("Enter No.of Quatity : " );
			quantity = sc.nextInt();
			System.out.println(" Enter price of prod2uct : " );
			price = sc.nextDouble();
			total = price * quantity;
			if (total >= 5000) {
				total -= (total * 0.10);
				System.out.println("This is your total (your 10% discount added ) : " + total);
				finalbill+=total;
			} else {
				finalbill+=total;
				System.out.println("This is your  bill : " + total);
			}
		}
		System.out.println("Your Final Bill is : "+finalbill);
	}

	public static void main(String args) {
		// TODO Auto-generated method stub
		CaseStudy s = new CaseStudy();
		s.ShoppingCart();

	}

}
