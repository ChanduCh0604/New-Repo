package oops;

import java.util.*;

class DelivaryCharges {
	int delivaryid;
	double distance;
	String partnername;

	void delivaryCharge() {
		System.out.println("The total delivary Charge for this distance is " + distance + " : ");
	}

	public DelivaryCharges(int delivaryid, double distance, String partnername) {
		super();
		this.delivaryid = delivaryid;
		this.distance = distance;
		this.partnername = partnername;
	}

	DelivaryCharges() {

	}
}

class BikeDelivary extends DelivaryCharges {

	public BikeDelivary(int delivaryid, double distance, String partnername) {

		super(delivaryid, distance, partnername);
	}

	BikeDelivary() {

	}

	Scanner sc = new Scanner(System.in);

	@Override
	void delivaryCharge() {
		// TODO Auto-generated method stub
		System.out.println("please Enter the distance : " + distance);
		distance = sc.nextDouble();
		System.out.println("This is the  delivary Charge for car : " + 10);
		delivaryid = 101;
		partnername = "Chandu";
		System.out.println("The delivary Partner Name is : "+partnername);
		System.out.println("The delivary id is : "+delivaryid);
		double total = distance * 10;
		System.out.println("The total delivary Charge for this distance is " + distance + " : " + total);
	}
}

class CycleDelivary extends DelivaryCharges {

	public CycleDelivary(int delivaryid, double distance, String partnername) {

		super(delivaryid, distance, partnername);
	}

	CycleDelivary() {

	}

	Scanner sc = new Scanner(System.in);

	@Override
	void delivaryCharge() {
		// TODO Auto-generated method stub
		System.out.println("please Enter the distance : " + distance);
		distance = sc.nextDouble();
		System.out.println("This is the  delivary Charge for car : " + 20);

		delivaryid = 102;
		partnername = "sekhar";
		double total = distance * 20;
		System.out.println("The delivary Partner Name is : "+partnername);
		System.out.println("The delivary id is : "+delivaryid);
		System.out.println("The total delivary Charge for this distance is " + distance + " : " + total);
	}
}

class ExpressDelivary extends DelivaryCharges {

	public ExpressDelivary(int delivaryid, double distance, String partnername) {

		super(delivaryid, distance, partnername);
	}

	Scanner sc = new Scanner(System.in);

	@Override
	void delivaryCharge() {
		// TODO Auto-generated method stub
		System.out.println("please Enter the distance : " );
		distance = sc.nextDouble();
		System.out.println("This is the  delivary Charge for car : " + 20);
		delivaryid = 103;
		partnername = "Reddy";
		System.out.println("The delivary Partner Name is : "+partnername);
		System.out.println("The delivary id is : "+delivaryid);
		double total = distance * 30;
		System.out.println("The total delivary Charge for this distance is " + distance + " : " + total);
	}

	ExpressDelivary() {
		super();
	}
}

public class Food {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("1. Bike Delivary ");
		System.out.println("2. Car Delivary ");
		System.out.println("3. Express Delivary ");
		System.out.println("Enter the choice : ");

//		CycleDelivary c = new CycleDelivary(102, sc.nextDouble(), "sekhar");
//		ExpressDelivary e = new ExpressDelivary(103, sc.nextDouble(), "reddy");
		BikeDelivary b = new BikeDelivary();
		CycleDelivary c = new CycleDelivary();
		ExpressDelivary e = new ExpressDelivary();
		int choice = sc.nextInt();

		if (choice == 1 && choice > 0) {
//			BikeDelivary b = new BikeDelivary(101, sc.nextDouble(), "Chandu");
			
			b.delivaryCharge();
		} else if (choice == 2) {
			c.delivaryCharge();
		} else if (choice == 3) {
			e.delivaryCharge();
		} else {
			System.out.println("Invalid Choice");
		}

//		switch (choice) {
//		case 1: {
//			
//			yield b.delivaryCharge();
//		}
//		default:
//			throw new IllegalArgumentException("Unexpected value: " + choice);
//		}

	}

}
