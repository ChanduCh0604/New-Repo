package com.corejava;

//import jdk.internal.org.jline.utils.Display;

public class Methods {
	static void add() {
		int a =10;
		int b = 20;
		System.out.println(a+b);
	}
	
	void display() {
		System.out.println("hey");
	}
	
	static {
		add();
		Methods m = new Methods();
		m.display();
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	}

}
