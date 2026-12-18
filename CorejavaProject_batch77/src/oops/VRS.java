package oops;

import java.util.Scanner;

class Vehical {
	private String vehicalNum;
	private String brand;
	private int rentperday;

	String getVehicalNum() {
		return vehicalNum;
	}

	void setVehicalNum(String vehicalNum) {
		this.vehicalNum = vehicalNum;
	}

	String getBrand() {
		return brand;
	}

	void setBrand(String brand) {
		this.brand = brand;
	}

	int getRentperday() {
		return rentperday;
	}

	void setRentperday(int rentperday) {
		this.rentperday = rentperday;
	}

	public Vehical(String vehicalNum, String brand, int rentperday) {
		super();
		this.vehicalNum = vehicalNum;
		this.brand = brand;
		this.rentperday = rentperday;
	}

	Vehical() {

	}

	void calculateRent() {
		System.out.println("This is the calculate method .. ");
	}
}

class Car extends Vehical {
	public Car(String vehicalNum, String brand, int rentperday) {
		super(vehicalNum, brand, rentperday);
	}

	Car() {

	}

	Scanner sc = new Scanner(System.in);

	@Override
	void calculateRent() {
		// TODO Auto-generated method stub
		setBrand("Tata");
		setVehicalNum("AP16EG4567");
		setRentperday(2799);
		System.out.println("Enter how many days you want to rent a car : ");
		int days = sc.nextInt();
		int total = days * getRentperday();

		System.out.println(" The Brand of the car : " + getBrand());
		System.out.println(" The Vehical number of the car : " + getVehicalNum());
		System.out.println("This is the rent per day : "+getRentperday());

		System.out.println("The tottal rent will be for the " + days + " days is : " + total);

	}

}

class bikerendtal extends Vehical {
	public bikerendtal(String vehicalNum, String brand, int rentperday) {
		super(vehicalNum, brand, rentperday);
	}

	bikerendtal() {

	}

	Scanner sc = new Scanner(System.in);

	@Override
	void calculateRent() {
		// TODO Auto-generated method stub
		setBrand("Royal Enfield ");
		setVehicalNum("AP40EG5897");
		setRentperday(1499);
		System.out.println("Enter how many days you want to rent a Bike : ");
		int days = sc.nextInt();
		int total = days * getRentperday();

		System.out.println(" The Brand of the Bike : " + getBrand());
		System.out.println(" The Vehical number of the Bike : " + getVehicalNum());
		System.out.println("This is the rent per day : "+getRentperday());

		System.out.println("The tottal rent will be for the " + days + " days is : " + total);

	}

}

public class VRS {
	{
		System.out.println("---------------------welcome to the rental ware-------------------");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		Car c = new Car();
		bikerendtal b = new bikerendtal();

		System.out.println("Choose the which vehical you want ");
		System.out.println("1. Car ");
		System.out.println("2. Bike ");
		int choice = sc.nextInt();

		if (choice == 1) {
			c.calculateRent();
		} else if (choice == 2) {
			b.calculateRent();
		} else {
			System.out.println("Invalid Choice so please choose correctly .. ");
		}

	}

}
