package oops;

import java.util.*;

class shape1 {
	static Scanner sc = new Scanner(System.in);
	void area() {
		System.out.println("The area of the circle ");
	}
}

class Circle extends shape1 {
	@Override
	void area() {
		System.out.println("Enter Radius of Circle : ");
		double r = sc.nextDouble();
		double x = 3.14 * (r * r);
		System.out.println("The area of the Circle "+x);
		
	}
}
class Rectangle extends shape1 {

	@Override
	void area() {
		System.out.println("Enter Length and breadth of Rectangle : ");
		int l = sc.nextInt();
		int b = sc.nextInt();
		int total = l * b;
		System.out.println("The area of the Circle "+total);
		
	}
}

public class Shape {

	public static void main(String[] args) {
//		
		Circle c =new Circle();
		c.area();
		Rectangle r = new Rectangle();
		r.area();

	}

}
