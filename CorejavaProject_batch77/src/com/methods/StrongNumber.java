package com.methods;

public class StrongNumber {

	static Long Fact(long n) {
		Long fact = 1l;
		if (n == 0) {
			return 1l;
		}
		for (int i = 1; i <= n; i++) {
			fact = fact * i;
		}
		return fact;
	}

	static long sumofdigits(long n) {
		long sum = 0;
		long r = 0;
		if(n == 0) {
			return sum+=n;
		}
		while (n > 0) {
			r = n % 10;
			n = n / 10;
			sum = sum + Fact(r);
//			sum+=r;
		}
		return sum;
	}

	static void CheckStrong(long n) {
		long x = sumofdigits(n);
		
		if(n == x) {
			System.out.println("Yes it is Strong Number : "+n);
		}else {
			System.out.println("Not a Strong Number ");
		}

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		CheckStrong(40585);
	}

}
