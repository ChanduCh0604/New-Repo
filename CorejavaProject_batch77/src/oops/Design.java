package oops;

//import java.util.*;

class dsgn {
	{
		System.out.println("................................This is the Product Details..........................");
	}
	private String brand;
	private double price;

	public dsgn(String brand, double price) {
		super();
		this.brand = brand;
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	void display() {
		System.out.println("The is the Desgin Template ... ");
	}

	dsgn() {

	}
}

class Laptop extends dsgn {
	
	public Laptop(String brand, double price) {
		super(brand, price);
	}

	int ram;
	String processor;

//	dsgn d = new dsgn("DELL", 5000.0);
	void cunIDE() {
		System.out.println("This from laptop properites where use use IDE's");
	}

	void compileCode() {
		System.out
				.println("In this laptop You compile the code and write the code in the easy way bcz of this processor"
						+ processor + "and this ram" + ram);
	}


	@Override
	void display() {
		
		// TODO Auto-generated method stub
		
		setBrand("dell");
		setPrice(15000.20);
		System.out.println("The brand of the laptop is " + getBrand());
		System.out.println("The Price of the laptop is " + getPrice());
		cunIDE();
		compileCode();
	}

	Laptop() {
		super();
	}
}

class Mobile extends dsgn {
	public Mobile(String brand, double price) {
		super(brand, price);
	}

	Mobile() {
		super();
	}

	String camera = "50 mp back cam + 16mp front cam";
	String battery = "65000 MAh battery + charge 1 hr for full capacity";

	void makeCall() {
		System.out.println("Ai Asisted for the calling" + battery);
	}

	void Takephoto() {
		System.out.println("you can have the good quality pic here are the specification " + camera);
	}

	@Override
	void display() {
		// TODO Auto-generated method stub
		setBrand("Apple");
		setPrice(105000.20);
//		dsgn d = new dsgn("Apple", 10000000.0);
		System.out.println("The brand of the Mobile is " + getBrand());
		System.out.println("The Price of the Mobile is " + getPrice());
		makeCall();
		Takephoto();

	}

}

public class Design {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Laptop l = new Laptop();
		l.display();
		Mobile m = new Mobile();
		m.display();

	}

}
