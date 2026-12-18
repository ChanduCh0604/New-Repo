package com.methods;

public class AlternativePrimes {

	static boolean isPrime(int n) {
		if (n == 0 || n == 1) {
			return false;
		}
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}

	static void range(int n, int m) {
		int count = 1;
		for (int i = n; i <= m; i++) {
			if (isPrime(i) && i <= m) {
				count++;

				if (count % 2 == 0) {
					System.out.println("Alternative primes : " + i);
				}
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		range(0, 100);

	}

}
