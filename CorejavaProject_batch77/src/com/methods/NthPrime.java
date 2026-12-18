package com.methods;

import java.util.*;

public class NthPrime {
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

	static void NthPrimeNum(int n) {
		int count = 0;
		int num = 2;
		while (count < n) {
			if (isPrime(num)) {
				count++;
				if (count == n) {
					System.out.println(num);
					break;
				}
			}
			num++;
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		NthPrimeNum(n);
	}
}