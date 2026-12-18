package com.methods;

public class SmallestPrimeInRange {

	static boolean isPrime(int n) {
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i <n / 2; i++) {
			if (n % i == 0) {
				System.out.println("not prime");
				return false;
			}
		}
		return true;
	}
	
	static void range(int n,int m) {
//		int n =2;
		for(int i = m;i >= n;i--) {
			int x = m;
			if(isPrime(i) && i>n) {
//				System.out.println("yes the number is in given range "+ i);
				if( x >= i) {
					System.out.println("highest prime in range :  "+ i);
					break;
				}else {
					continue;
				}
				
			}
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		isPrime(4);
	}

}
