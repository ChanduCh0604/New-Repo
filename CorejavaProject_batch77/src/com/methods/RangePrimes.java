package com.methods;

public class RangePrimes {
////12345 - 5,3,2
/// 13,
/// 
	static boolean isPrime(int n) {
		if(n <= 1)
			return false;
		
		for(int i = 2;i <= n / 2; i++) {
			if(n % i == 0)
				return false;
		}
		
		return true;
	}
	static int count;
	
	static void rangedisplay(int n) {
		int temp = n;
		
		while(n > 0) {
			n /=10;
			count++;
		}
		int x = 10;
		int r = 0;
		int rangecount = count;
		while(temp > 0) {
			r = temp % x;
		
			if(isPrime(r)) {
				System.out.println("the prime is  : "+r);
			}
			temp/=10;
		}
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		rangedisplay(12345);
	}

}
