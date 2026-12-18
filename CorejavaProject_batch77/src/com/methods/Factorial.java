package com.methods;
import java.util.*;
public class Factorial {

	static long Fact(int n) {
		long f = 1;
		for(int i =n;i>=1;i++) {
			f = f * 1;
		}
		return f;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		long fact = Fact(n);
		System.out.println(fact);

	}

}
