package com.methods;

import java.util.*;

public class MobilesBill {

	static Scanner sc = new Scanner(System.in);
	String Model;
	int quantity;
	double price;
	double delivarycharge;

	MobilesBill() {
		System.out.println("Enter Model : ");
		this(sc.next());
	}

	MobilesBill(String Model) {
		System.out.println("Enter Quatity : ");
		this(Model, sc.nextInt());
	}

	MobilesBill(String Model, int quantity) {
		System.out.println("Enter Price : ");
		this(Model, quantity, sc.nextInt());
	}

	MobilesBill(String Model, int quantity, double price) {
		System.out.println("Enter Delivary Charge : ");
		this(Model, quantity, price, sc.nextDouble());

	}

	MobilesBill(String model, int quantity, double price, double delivarycharge) {
		this.Model = model;
		this.quantity = quantity;
		this.price = price;
		this.delivarycharge = delivarycharge;
		System.out.println("---------------------------------------------------------------------");
		System.out.println("model : " + model);
		System.out.println("quantity : " + quantity);
		System.out.println("price : " + price);
		System.out.println("delivaryCharge : " + delivarycharge);
		System.out.println("Mobile Cost : " + MobileCost());
		System.out.println("Final Cost : " + finalprice());
	}

	double MobileCost() {
		double x = price * quantity;
		return x;
	}

	double finalprice() {
		double y = delivarycharge + MobileCost();
		return y;
	}

	public static 
	void main(String[] args) {
		MobilesBill m = new MobilesBill();

	}
}
