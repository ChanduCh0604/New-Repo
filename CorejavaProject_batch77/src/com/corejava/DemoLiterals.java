package com.corejava;

public class DemoLiterals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("-----------------BOXING--------------");
		int a =10;
		Integer A  = a;
		System.out.println(A);
		
		int b = A;
		System.out.println(b);
		System.out.println("-----------------Integral Literal--------------");
		int x = 132;
		System.out.println(x);
		int x1 = 0123;
		System.out.println(x1);
		int x2 = 0xabc123;
		System.out.println(x2);
		int x3 = 0b1111000111000110011111111110000;
		System.out.println("Binery"+x3);
		System.out.println("-----------------Floating Litrals--------------");
		float f  = 123;
		System.out.println(f);
		float f1  = 0123;
		System.out.println(f1);
		float f2 = 123f;
		System.out.println(f2);
		float f3 = 1032.3f;
		System.out.println(f3);
		
		double d = 1234;
		System.out.println(d);
		double d1 = 123d;
		System.out.println(d1);
		double d2 = 123.54d;
		System.out.println(d2);
		double d3 =0123;
		System.out.println(d3);
		
//		double d4 =0x123456.5d
//		float f4 = 0x123a4.5f;
		System.out.println("-----------------char Litrals--------------");
		char c = 'A';
		System.out.println(c);
		char c1= 72;
		System.out.println(c1);
		char c2 = '\u5252';
		System.out.println(c2);
		System.out.println("-----------------Boolean Litrals--------------");
		boolean boo =true;
		if(boo) {
			System.out.println("Happy");
		}else {
			System.out.println("Not Happy");
		}
		System.out.println("-----------------String Litrals--------------");
		String s = "Java";
		System.out.println(s);
		String s1 = null;
		s1 = new String("Chandu");
		System.out.println(s1);
		
		

	}

}
